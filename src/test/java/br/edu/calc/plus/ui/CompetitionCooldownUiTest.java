package br.edu.calc.plus.ui;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.api.extension.TestWatcher;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.web.server.LocalServerPort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.TestPropertySource;

import br.edu.calc.plus.domain.Partida;
import br.edu.calc.plus.domain.Usuario;
import br.edu.calc.plus.repo.PartidaRepo;
import br.edu.calc.plus.repo.UsuarioRepo;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestPropertySource(properties = {
        "spring.datasource.url=jdbc:h2:mem:ct_a_04;MODE=MySQL;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.jpa.hibernate.ddl-auto=create-drop",
        "spring.jpa.show-sql=false"
})
class CompetitionCooldownUiTest {

    private static final String LOGIN = "ct-a04";
    private static final String PASSWORD = "SenhaCorreta1!";

    @LocalServerPort
    private int port;

    @Autowired
    private UsuarioRepo usuarioRepo;

    @Autowired
    private PartidaRepo partidaRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    private WebDriver driver;

    @RegisterExtension
    final TestWatcher screenshotOnFailure = new TestWatcher() {
        @Override
        public void testFailed(ExtensionContext context, Throwable cause) {
            try {
                if (driver instanceof TakesScreenshot) {
                    Path screenshotDirectory = Paths.get("target", "screenshots");
                    Files.createDirectories(screenshotDirectory);
                    Path screenshot = screenshotDirectory.resolve(
                            context.getRequiredTestMethod().getName() + ".png");
                    Files.write(screenshot, ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES));
                }
            } catch (IOException | WebDriverException screenshotFailure) {
                cause.addSuppressed(screenshotFailure);
            } finally {
                fecharNavegador();
            }
        }

        @Override
        public void testSuccessful(ExtensionContext context) {
            fecharNavegador();
        }

        @Override
        public void testAborted(ExtensionContext context, Throwable cause) {
            fecharNavegador();
        }
    };

    @BeforeEach
    void prepararUsuarioECompeticaoAnterior() {
        partidaRepo.deleteAll();
        usuarioRepo.deleteAll();

        Usuario usuario = usuarioRepo.save(new Usuario(
                null,
                "Teste CT A04",
                LOGIN,
                "ct-a04@example.com",
                passwordEncoder.encode(PASSWORD),
                "Teste",
                LocalDate.of(1990, 1, 1)));

        Partida partidaAnterior = new Partida(
                null,
                LocalDateTime.now().minusHours(2),
                0,
                120);
        partidaAnterior.setUsuario(usuario);
        partidaRepo.save(partidaAnterior);
    }

    void fecharNavegador() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    void usuarioQueCompetiuHaDuasHorasVeAvisoAoTentarIniciarOutraCompeticao() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments(Arrays.asList(
                "--headless", "--disable-gpu", "--no-sandbox", "--window-size=1280,900"));
        driver = new ChromeDriver(options);

        CompeticaoPage page = new CompeticaoPage(driver, "http://localhost:" + port);
        page.login(LOGIN, PASSWORD, "Teste CT A04");
        page.openCompetitions();

        String pageText = page.tryStartingCompetition();

        assertTrue(pageText.contains(CompeticaoPage.waitMessage()),
                "O sistema deve avisar que o usuário já competiu hoje.");
    }
}

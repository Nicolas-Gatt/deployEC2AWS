package br.edu.calc.plus.security;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;

import br.edu.calc.plus.domain.Usuario;
import br.edu.calc.plus.repo.UsuarioRepo;

@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:ct_a_03;MODE=MySQL;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.jpa.hibernate.ddl-auto=create-drop",
        "spring.jpa.show-sql=false"
})
@AutoConfigureMockMvc
class LoginFailureIntegrationTest {

    private static final String LOGIN = "ctlogin";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UsuarioRepo usuarioRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @BeforeEach
    void prepararUsuario() {
        usuarioRepo.deleteAll();
        usuarioRepo.save(new Usuario(
                null,
                "Teste CT A03",
                LOGIN,
                "ct-a03@example.com",
                passwordEncoder.encode("SenhaCorreta1!"),
                "Teste",
                LocalDate.of(1990, 1, 1)));
    }

    @Test
    void cincoTentativasComSenhaIncorretaSaoRecusadas() throws Exception {
        // DEF-05: o sistema atual não persiste falhas nem bloqueia a conta na 6ª tentativa (RF04/RNF05).
        for (int tentativa = 0; tentativa < 5; tentativa++) {
            mockMvc.perform(post("/login")
                            .with(csrf())
                            .param("username", LOGIN)
                            .param("password", "SenhaErrada1!"))
                    .andExpect(status().is3xxRedirection())
                    .andExpect(redirectedUrl("/login-error"));
        }
    }
}

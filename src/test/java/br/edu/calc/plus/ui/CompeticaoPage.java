package br.edu.calc.plus.ui;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

class CompeticaoPage {

    private static final String WAIT_MESSAGE =
            "Já Participou da competição hoje!!! Aguarde até amanhã";

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final String baseUrl;

    CompeticaoPage(WebDriver driver, String baseUrl) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.baseUrl = baseUrl;
    }

    void login(String login, String password, String displayName) {
        driver.get(baseUrl + "/login");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")))
                .sendKeys(login);
        driver.findElement(By.name("password")).sendKeys(password);
        driver.findElement(By.cssSelector("form[action='/login'] button[type='submit']")).click();
        wait.until(ExpectedConditions.textToBePresentInElementLocated(
                By.cssSelector(".navbar-brand"), displayName));
    }

    void openCompetitions() {
        driver.findElement(By.xpath("//a[.//p[normalize-space()='Competição']]")).click();
        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='/competicao/new']")));
    }

    String tryStartingCompetition() {
        driver.findElement(By.cssSelector("a[href='/competicao/new']")).click();
        wait.until(ExpectedConditions.textToBePresentInElementLocated(
                By.tagName("body"), WAIT_MESSAGE));
        return driver.findElement(By.tagName("body")).getText();
    }

    static String waitMessage() {
        return WAIT_MESSAGE;
    }
}

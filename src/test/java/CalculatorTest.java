import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import pageobjects.*;

import static org.assertj.core.api.Assertions.assertThat;

public class CalculatorTest extends BaseTest {

    CalculatorPage calculatorPage;
    WebDriverWait wait;

    void login() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String username = "Test" + System.currentTimeMillis();
        String password = "Test1234!";

        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickRegisterButton();
        wait.until(ExpectedConditions.urlContains("/register"));

        RegistrationPage registrationPage = new RegistrationPage(driver);
        registrationPage.registerAs(username, username + "@test.lt", password, password);
        wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("/register")));

        driver.get(BASE_URL + "/login");
        wait.until(ExpectedConditions.urlContains("/login"));
        loginPage = new LoginPage(driver);
        loginPage.loginAs(username, password);
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("nav.navbar")));
    }

    @Test
    void additionTest() {
        login();
        calculatorPage = new CalculatorPage(driver);
        calculatorPage.calculate("2", "3", "Addition");

        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".calculateContainer h1")));
        assertThat(calculatorPage.getResult()).isEqualTo("2 + 3 = 5");
    }

    @Test
    void subtractionTest() {
        login();
        calculatorPage = new CalculatorPage(driver);
        calculatorPage.calculate("10", "4", "Subtraction");

        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".calculateContainer h1")));
        assertThat(calculatorPage.getResult()).isEqualTo("10 - 4 = 6");
    }

    @Test
    void multiplicationTest() {
        login();
        calculatorPage = new CalculatorPage(driver);
        calculatorPage.calculate("7", "8", "Multiplication");

        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".calculateContainer h1")));
        assertThat(calculatorPage.getResult()).isEqualTo("7 * 8 = 56");
    }

    @Test
    void divisionTest() {
        login();
        calculatorPage = new CalculatorPage(driver);
        calculatorPage.calculate("20", "4", "Division");

        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".calculateContainer h1")));
        assertThat(calculatorPage.getResult()).isEqualTo("20 / 4 = 5");
    }

    @Test
    void divisionByZeroTest() {
        login();
        calculatorPage = new CalculatorPage(driver);
        calculatorPage.calculate("10", "0", "Division");

        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".error-message")));
        assertThat(calculatorPage.isErrorMessageDisplayed()).isTrue();
    }
}
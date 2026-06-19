import org.junit.jupiter.api.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import pageobjects.LoginPage;
import pageobjects.RegistrationPage;

import static org.assertj.core.api.Assertions.assertThat;

public class RegistrationTest extends BaseTest {

    @Test
    void registrationTest_success() {
        String username = "Test" + System.currentTimeMillis();
        String password = "Test1234!";
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 1. Iš login einame į register
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickRegisterButton();
        wait.until(ExpectedConditions.urlContains("/register"));

        // 2. Užpildom formą
        RegistrationPage registrationPage = new RegistrationPage(driver);
        registrationPage.registerAs(username, username + "@test.lt", password, password);

        // 3. Patikrinam, kad nukreipė į login po sėkmingos registracijos
        wait.until(ExpectedConditions.urlContains("/login"));
        assertThat(driver.getCurrentUrl()).contains("/login");
    }

    @Test
    void registrationTest_passwordsDontMatch() {
        String username = "Test" + System.currentTimeMillis();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 1. Iš login einame į register
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickRegisterButton();
        wait.until(ExpectedConditions.urlContains("/register"));

        // 2. Užpildom formą su nesutampančiais slaptažodžiais
        RegistrationPage registrationPage = new RegistrationPage(driver);
        registrationPage.registerAs(username, username + "@test.lt", "Test1234!", "Kitoks1234!");

        // 3. Patikrinam, kad rodoma klaida
        assertThat(registrationPage.isErrorMessageDisplayed()).isTrue();
    }
}
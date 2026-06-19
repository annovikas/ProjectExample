import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import pageobjects.HomePage;
import pageobjects.LoginPage;
import pageobjects.RegistrationPage;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginTest extends BaseTest {

    @Test
    void loginTest_success() {
        String username = "Test" + System.currentTimeMillis();
        String password = "Test1234!";
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 1. Einame į register
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickRegisterButton();
        wait.until(ExpectedConditions.urlContains("/register"));

        // 2. Registruojamės
        RegistrationPage registrationPage = new RegistrationPage(driver);
        registrationPage.registerAs(username, username + "@test.lt", password, password);
        wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("/register")));

        // 3. Einame į login
        driver.get(BASE_URL + "/login");
        wait.until(ExpectedConditions.urlContains("/login"));

        // 4. Prisijungiame
        loginPage = new LoginPage(driver);
        loginPage.loginAs(username, password);
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("nav.navbar")));

        // 5. Patikrinimai
        HomePage homePage = new HomePage(driver);
        assertThat(homePage.isLoggedIn()).isTrue();
        assertThat(homePage.getUsernameText()).contains(username);
    }

    @Test
    void loginTest_failWrongCredentials() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs("neegzistuojantis_" + System.currentTimeMillis(), "BlogasSlaptazodis!");
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".error-message-login")));

        assertThat(loginPage.isErrorMessageDisplayed()).isTrue();
    }
}
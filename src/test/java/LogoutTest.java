import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import pageobjects.*;

import static org.assertj.core.api.Assertions.assertThat;

public class LogoutTest extends BaseTest {

    @Test
    void logoutTest() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String username = "Test" + System.currentTimeMillis();
        String password = "Test1234!";

        // 1. Registracija
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickRegisterButton();
        wait.until(ExpectedConditions.urlContains("/register"));

        RegistrationPage registrationPage = new RegistrationPage(driver);
        registrationPage.registerAs(username, username + "@test.lt", password, password);
        wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("/register")));

        // 2. Prisijungimas
        driver.get(BASE_URL + "/login");
        wait.until(ExpectedConditions.urlContains("/login"));
        loginPage = new LoginPage(driver);
        loginPage.loginAs(username, password);
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("nav.navbar")));

        // 3. Tikrinam, kad prisijungęs
        HomePage homePage = new HomePage(driver);
        assertThat(homePage.isLoggedIn()).isTrue();

        // 4. Atsijungiam
        homePage.clickSignOut();
        wait.until(ExpectedConditions.urlContains("/login"));

        // 5. Tikrinam, kad atsijungęs (grąžino į login puslapį)
        assertThat(driver.getCurrentUrl()).contains("/login");
        assertThat(homePage.isLoggedIn()).isFalse();
    }
}

import org.junit.jupiter.api.Test;
import pageobjects.HomePage;
import pageobjects.LoginPage;

import static org.assertj.core.api.Assertions.assertThat;

public class LogoutTest extends BaseTest {

    HomePage homePage;
    LoginPage loginPage;

    @Test
    void logoutTest() {
        homePage = new HomePage(driver);
        loginPage = new LoginPage(driver);

        // Pirmiausia prisijungiam
        homePage.clickLoginLink();
        loginPage.typeUsername("testuser");
        loginPage.typePassword("Test1234!");
        loginPage.clickLoginButton();

        // ASSERT: tikrai prisijungę
        assertThat(homePage.isLoggedIn()).isTrue();

        // Atsijungiam
        homePage.clickLogoutLink();

        // ASSERT: matomas Login link (vadinasi, atsijungę)
        assertThat(homePage.isLoginLinkVisible()).isTrue();
    }
}

import org.junit.jupiter.api.Test;
import pageobjects.HomePage;
import pageobjects.LoginPage;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginTest extends BaseTest {

    HomePage homePage;
    LoginPage loginPage;

    @Test
    void loginTest() {
        homePage = new HomePage(driver);
        loginPage = new LoginPage(driver);

        homePage.clickLoginLink();
        loginPage.typeUsername("testuser");
        loginPage.typePassword("Test1234!");
        loginPage.clickLoginButton();

        // ASSERT: po sėkmingo login vartotojas yra prisijungęs
        assertThat(homePage.isLoggedIn()).isTrue();
    }

    @Test
    void loginTestFail() {
        homePage = new HomePage(driver);
        loginPage = new LoginPage(driver);

        homePage.clickLoginLink();
        loginPage.typeUsername("testuser");
        loginPage.typePassword("BlogasSlaptazodis!");
        loginPage.clickLoginButton();

        // ASSERT: rodomas klaidos pranešimas
        assertThat(loginPage.isErrorMessageDisplayed()).isTrue();
    }
}

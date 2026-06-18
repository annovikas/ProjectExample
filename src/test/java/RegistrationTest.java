import org.junit.jupiter.api.Test;
import pageobjects.HomePage;
import pageobjects.RegistrationPage;

import static org.assertj.core.api.Assertions.assertThat;
import static utils.DataGenerator.*;

public class RegistrationTest extends BaseTest {

    HomePage homePage;
    RegistrationPage registrationPage;

    @Test
    void registrationTest() {
        homePage = new HomePage(driver);
        registrationPage = new RegistrationPage(driver);

        homePage.clickRegisterLink();
        registrationPage.typeUsername(generateUsername());
        registrationPage.typeEmail(generateEmail());
        registrationPage.typePassword(generatePassword());
        registrationPage.typeConfirmPassword(generatePassword());
        registrationPage.clickRegisterButton();

        // ASSERT: po registracijos vartotojas prisijungęs (arba persiunčia į login)
        assertThat(homePage.isLoggedIn()).isTrue();
    }

    @Test
    void registrationTestPasswordsDontMatch() {
        homePage = new HomePage(driver);
        registrationPage = new RegistrationPage(driver);

        homePage.clickRegisterLink();
        registrationPage.typeUsername(generateUsername());
        registrationPage.typeEmail(generateEmail());
        registrationPage.typePassword("Test1234!");
        registrationPage.typeConfirmPassword("Kitoks1234!");
        registrationPage.clickRegisterButton();

        // ASSERT: rodoma klaida apie nesutampančius slaptažodžius
        assertThat(registrationPage.isErrorMessageDisplayed()).isTrue();
    }
}

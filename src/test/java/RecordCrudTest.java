import org.junit.jupiter.api.Test;
import pageobjects.HomePage;
import pageobjects.LoginPage;
import pageobjects.RecordPage;

import static org.assertj.core.api.Assertions.assertThat;
import static utils.DataGenerator.*;

public class RecordCrudTest extends BaseTest {

    HomePage homePage;
    LoginPage loginPage;
    RecordPage recordPage;

    // Helper - prisijungimas, kad nesidubliuotų kode
    void login() {
        homePage = new HomePage(driver);
        loginPage = new LoginPage(driver);
        homePage.clickLoginLink();
        loginPage.typeUsername("testuser");
        loginPage.typePassword("Test1234!");
        loginPage.clickLoginButton();
    }

    @Test
    void createRecordTest() {
        login();
        recordPage = new RecordPage(driver);

        String title = generateTitle();
        recordPage.typeTitle(title);
        recordPage.typeContent(generateContent());
        recordPage.clickSaveButton();

        // ASSERT: įrašas atsirado sąraše
        assertThat(recordPage.recordExists(title)).isTrue();
    }

    @Test
    void editRecordTest() {
        login();
        recordPage = new RecordPage(driver);

        // Sukuriam įrašą
        String originalTitle = generateTitle();
        recordPage.typeTitle(originalTitle);
        recordPage.typeContent(generateContent());
        recordPage.clickSaveButton();

        // Redaguojam
        String newTitle = "Edited_" + System.currentTimeMillis();
        recordPage.clickEditByTitle(originalTitle);
        recordPage.typeTitle(newTitle);
        recordPage.clickSaveButton();

        // ASSERT: naujas pavadinimas matomas
        assertThat(recordPage.recordExists(newTitle)).isTrue();
    }

    @Test
    void deleteRecordTest() {
        login();
        recordPage = new RecordPage(driver);

        // Sukuriam įrašą
        String title = generateTitle();
        recordPage.typeTitle(title);
        recordPage.typeContent(generateContent());
        recordPage.clickSaveButton();

        // Ištrinam
        recordPage.clickDeleteByTitle(title);

        // ASSERT: įrašo nebėra sąraše
        assertThat(recordPage.recordExists(title)).isFalse();
    }

    @Test
    void searchRecordTest() {
        login();
        recordPage = new RecordPage(driver);

        // Sukuriam unikalų įrašą
        String uniqueTitle = "SearchTest_" + System.currentTimeMillis();
        recordPage.typeTitle(uniqueTitle);
        recordPage.typeContent(generateContent());
        recordPage.clickSaveButton();

        // Ieškom
        recordPage.typeSearch(uniqueTitle);
        recordPage.clickSearchButton();

        // ASSERT: paieška randa įrašą
        assertThat(recordPage.recordExists(uniqueTitle)).isTrue();
    }

    @Test
    void searchRecordNotFoundTest() {
        login();
        recordPage = new RecordPage(driver);

        recordPage.typeSearch("NeegzistuojantisIrasas_xyz999");
        recordPage.clickSearchButton();

        // ASSERT: paieška negrąžina rezultatų
        assertThat(recordPage.getRecordsCount()).isEqualTo(0);
    }
}

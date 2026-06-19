import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import pageobjects.*;

import static org.assertj.core.api.Assertions.assertThat;

public class RecordCrudTest extends BaseTest {

    private WebDriverWait wait;

    void login() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String username = "Test" + System.currentTimeMillis();
        String password = "Test1234!";

        // Registracija
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickRegisterButton();
        wait.until(ExpectedConditions.urlContains("/register"));

        RegistrationPage registrationPage = new RegistrationPage(driver);
        registrationPage.registerAs(username, username + "@test.lt", password, password);
        wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("/register")));

        // Prisijungimas
        driver.get(BASE_URL + "/login");
        wait.until(ExpectedConditions.urlContains("/login"));
        loginPage = new LoginPage(driver);
        loginPage.loginAs(username, password);
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("nav.navbar")));
    }

    // ===== CREATE =====

    @Test
    void createRecordTest() {
        login();

        // Sukuriam skaičiavimą
        CalculatorPage calculatorPage = new CalculatorPage(driver);
        calculatorPage.calculate("5", "6", "Addition");

        // Laukiam rezultato puslapio
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".calculateContainer h1")));
        assertThat(calculatorPage.getResult()).isEqualTo("5 + 6 = 11");

        // Einam į Calculations sąrašą
        HomePage homePage = new HomePage(driver);
        homePage.clickCalculations();
        wait.until(ExpectedConditions.urlContains("/numbers"));

        // Tikrinam, kad įrašas atsirado
        RecordPage recordPage = new RecordPage(driver);
        assertThat(recordPage.recordExists("5", "+", "6", "11")).isTrue();
    }

    @Test
    void createRecordTest_divisionByZero() {
        login();

        // Bandome dalinti iš nulio
        CalculatorPage calculatorPage = new CalculatorPage(driver);
        calculatorPage.calculate("6", "0", "Division");

        // Tikrinam, kad rodoma klaida
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".error-message")));
        assertThat(calculatorPage.isErrorMessageDisplayed()).isTrue();
    }

    // Paieska per show

    @Test
    void searchRecordTest() {
        login();

        // Sukuriam įrašą
        CalculatorPage calculatorPage = new CalculatorPage(driver);
        calculatorPage.calculate("8", "3", "Addition");
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".calculateContainer h1")));

        // Einam į Calculations sąrašą
        driver.get(BASE_URL + "/numbers");
        wait.until(ExpectedConditions.urlContains("/numbers"));

        // Spaudžiam Show ant to įrašo
        RecordPage recordPage = new RecordPage(driver);
        recordPage.clickShowByRecord("8", "+", "3");
        wait.until(ExpectedConditions.urlContains("/view"));

        // Tikrinam, kad detali informacija teisinga
        String pageText = driver.findElement(By.cssSelector(".container-info")).getText();
        assertThat(pageText).contains("8");
        assertThat(pageText).contains("+");
        assertThat(pageText).contains("3");
        assertThat(pageText).contains("11");
    }

    @Test
    void searchRecordTest_notFound() {
        login();

        // Einam į Calculations sąrašą
        driver.get(BASE_URL + "/numbers");
        wait.until(ExpectedConditions.urlContains("/numbers"));

        // Tikrinam, kad neegzistuojančio įrašo nėra lentelėje
        RecordPage recordPage = new RecordPage(driver);
        assertThat(recordPage.recordExists("999", "+", "999", "1998")).isFalse();
    }

    @Test
    void editRecordTest() {
        login();

        // Sukuriam įrašą
        CalculatorPage calculatorPage = new CalculatorPage(driver);
        calculatorPage.calculate("8", "3", "Addition");
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".calculateContainer h1")));

        // Einam į Calculations
        driver.get(BASE_URL + "/numbers");
        wait.until(ExpectedConditions.urlContains("/numbers"));

        // Spaudžiam Edit
        RecordPage recordPage = new RecordPage(driver);
        recordPage.clickEditByRecord("8", "+", "3");
        wait.until(ExpectedConditions.urlContains("/update"));

        // Keičiam number1: 8 → 20, result: 11 → 23
        WebElement number1 = driver.findElement(By.name("number1"));
        number1.clear();
        number1.sendKeys("20");

        WebElement result = driver.findElement(By.name("result"));
        result.clear();
        result.sendKeys("23");

        // Spaudžiam Update
        driver.findElement(By.cssSelector("button.btn-update")).click();
        wait.until(ExpectedConditions.urlContains("/view"));

// Einam į Calculations sąrašą patikrinti
        driver.get(BASE_URL + "/numbers");
        wait.until(ExpectedConditions.urlContains("/numbers"));

// Tikrinam, kad atnaujintas įrašas egzistuoja
        recordPage = new RecordPage(driver);
        assertThat(recordPage.recordExists("20", "+", "3", "23")).isTrue();
    }

    @Test
    void editRecordTest_noChanges() {
        login();

        // Sukuriam įrašą
        CalculatorPage calculatorPage = new CalculatorPage(driver);
        calculatorPage.calculate("7", "2", "Subtraction");
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".calculateContainer h1")));

        // Einam į Calculations
        driver.get(BASE_URL + "/numbers");
        wait.until(ExpectedConditions.urlContains("/numbers"));

        // Spaudžiam Edit
        RecordPage recordPage = new RecordPage(driver);
        recordPage.clickEditByRecord("7", "-", "2");
        wait.until(ExpectedConditions.urlContains("/update"));

        // Spaudžiam Back (nekeičiam nieko)
        driver.findElement(By.cssSelector("button.btn2")).click();
        wait.until(ExpectedConditions.urlContains("/numbers"));

        // Tikrinam, kad originalus įrašas nepakitęs
        recordPage = new RecordPage(driver);
        assertThat(recordPage.recordExists("7", "-", "2", "5")).isTrue();
    }

    // ===== DELETE =====

    @Test
    void deleteRecordTest() {
        login();

        // Sukuriam įrašą
        CalculatorPage calculatorPage = new CalculatorPage(driver);
        calculatorPage.calculate("9", "1", "Addition");
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".calculateContainer h1")));

        // Einam į Calculations
        driver.get(BASE_URL + "/numbers");
        wait.until(ExpectedConditions.urlContains("/numbers"));

        // Užfiksuojam kiek įrašų PRIEŠ trynimą
        RecordPage recordPage = new RecordPage(driver);
        int countBefore = recordPage.getRecordsCount();

        // Spaudžiam Delete
        recordPage.clickDeleteByRecord("9", "+", "1");

        // Priimam confirm dialogą
        driver.switchTo().alert().accept();

        // Perkraunam puslapį
        driver.get(BASE_URL + "/numbers");
        wait.until(ExpectedConditions.urlContains("/numbers"));

        // Tikrinam, kad įrašų sumažėjo vienu
        recordPage = new RecordPage(driver);
        int countAfter = recordPage.getRecordsCount();
        assertThat(countAfter).isEqualTo(countBefore - 1);
    }

    @Test
    void deleteRecordTest_cancelled() {
        login();

        // Sukuriam įrašą
        CalculatorPage calculatorPage = new CalculatorPage(driver);
        calculatorPage.calculate("4", "2", "Multiplication");
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".calculateContainer h1")));

        // Einam į Calculations
        driver.get(BASE_URL + "/numbers");
        wait.until(ExpectedConditions.urlContains("/numbers"));

        // Tikrinam, kad įrašas egzistuoja
        RecordPage recordPage = new RecordPage(driver);
        assertThat(recordPage.recordExists("4", "*", "2", "8")).isTrue();

        // Spaudžiam Delete
        recordPage.clickDeleteByRecord("4", "*", "2");

        // ATŠAUKIAM confirm dialogą (Cancel)
        driver.switchTo().alert().dismiss();

        // Tikrinam, kad įrašas VIS DAR egzistuoja
        assertThat(recordPage.recordExists("4", "*", "2", "8")).isTrue();
    }
}

import org.junit.jupiter.api.Test;
import pageobjects.CalculatorPage;

import static org.assertj.core.api.Assertions.assertThat;

public class CalculatorTest extends BaseTest {

    CalculatorPage calculatorPage;

    @Test
    void additionTest() {
        calculatorPage = new CalculatorPage(driver);

        calculatorPage.typeNumber1("2");
        calculatorPage.typeNumber2("3");
        calculatorPage.selectOperation("+");
        calculatorPage.clickCalculate();

        // ASSERT: 2 + 3 = 5
        assertThat(calculatorPage.getResult()).isEqualTo("5");
    }

    @Test
    void subtractionTest() {
        calculatorPage = new CalculatorPage(driver);

        calculatorPage.typeNumber1("10");
        calculatorPage.typeNumber2("4");
        calculatorPage.selectOperation("-");
        calculatorPage.clickCalculate();

        // ASSERT: 10 - 4 = 6
        assertThat(calculatorPage.getResult()).isEqualTo("6");
    }

    @Test
    void multiplicationTest() {
        calculatorPage = new CalculatorPage(driver);

        calculatorPage.typeNumber1("7");
        calculatorPage.typeNumber2("8");
        calculatorPage.selectOperation("*");
        calculatorPage.clickCalculate();

        // ASSERT: 7 * 8 = 56
        assertThat(calculatorPage.getResult()).isEqualTo("56");
    }

    @Test
    void divisionTest() {
        calculatorPage = new CalculatorPage(driver);

        calculatorPage.typeNumber1("20");
        calculatorPage.typeNumber2("4");
        calculatorPage.selectOperation("/");
        calculatorPage.clickCalculate();

        // ASSERT: 20 / 4 = 5
        assertThat(calculatorPage.getResult()).isEqualTo("5");
    }

    @Test
    void divisionByZeroTest() {
        calculatorPage = new CalculatorPage(driver);

        calculatorPage.typeNumber1("10");
        calculatorPage.typeNumber2("0");
        calculatorPage.selectOperation("/");
        calculatorPage.clickCalculate();

        // ASSERT: rodomas klaidos pranešimas arba "Infinity" / "Error"
        // Egzamine pasitikslink ką aplikacija rodo ir pakeisk:
        assertThat(calculatorPage.isErrorMessageDisplayed()).isTrue();
    }

    @Test
    void clearTest() {
        calculatorPage = new CalculatorPage(driver);

        calculatorPage.typeNumber1("5");
        calculatorPage.typeNumber2("5");
        calculatorPage.selectOperation("+");
        calculatorPage.clickCalculate();

        // Patikrinam, kad rezultatas buvo
        assertThat(calculatorPage.getResult()).isEqualTo("10");

        // Spaudžiam Clear
        calculatorPage.clickClear();

        // ASSERT: rezultato laukas tuščias
        assertThat(calculatorPage.getResult()).isEmpty();
    }
}

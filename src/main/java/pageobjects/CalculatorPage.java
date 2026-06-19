package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class CalculatorPage extends BasePage {

    @FindBy(name = "number1")
    private WebElement number1Input;

    @FindBy(name = "number2")
    private WebElement number2Input;

    @FindBy(name = "operation")
    private WebElement operationSelect;

    @FindBy(css = "button.btn-calculate")
    private WebElement calculateButton;

    // Rezultato puslapio elementas
    @FindBy(css = ".calculateContainer h1")
    private WebElement resultText;

    public CalculatorPage(WebDriver driver) {
        super(driver);
    }

    public void typeNumber1(String number) {
        number1Input.clear();
        number1Input.sendKeys(number);
    }

    public void typeNumber2(String number) {
        number2Input.clear();
        number2Input.sendKeys(number);
    }

    public void selectOperation(String visibleText) {
        new Select(operationSelect).selectByVisibleText(visibleText);
    }

    public void clickCalculate() {
        calculateButton.click();
    }

    public String getResult() {
        return resultText.getText();
    }

    public void calculate(String num1, String num2, String operation) {
        typeNumber1(num1);
        typeNumber2(num2);
        selectOperation(operation);
        clickCalculate();
    }
}
package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class CalculatorPage extends BasePage {

    // ===== ĮVESTIES LAUKAI =====
    // Locator'ius pakeisk pagal egzamino aplikaciją (F12 -> Inspect)

    @FindBy(css = "#number1")
    private WebElement number1Input;

    @FindBy(css = "#number2")
    private WebElement number2Input;

    // ===== OPERACIJA =====
    // Variantas A: dropdown
    @FindBy(css = "#operation")
    private WebElement operationSelect;

    // Variantas B: atskiri mygtukai (jei nėra dropdown)
    @FindBy(css = "button#plus")
    private WebElement plusButton;

    @FindBy(css = "button#minus")
    private WebElement minusButton;

    @FindBy(css = "button#multiply")
    private WebElement multiplyButton;

    @FindBy(css = "button#divide")
    private WebElement divideButton;

    // ===== VEIKSMŲ MYGTUKAI =====

    @FindBy(css = "button#calculate")
    private WebElement calculateButton;

    @FindBy(css = "button#clear")
    private WebElement clearButton;

    // ===== REZULTATAS =====

    @FindBy(css = "#result")
    private WebElement resultField;

    public CalculatorPage(WebDriver driver) {
        super(driver);
    }

    // ===== ĮVESTIES METODAI =====

    public void typeNumber1(String number) {
        number1Input.clear();
        number1Input.sendKeys(number);
    }

    public void typeNumber2(String number) {
        number2Input.clear();
        number2Input.sendKeys(number);
    }

    // ===== OPERACIJOS METODAI =====
    // Variantas A: jei UI naudoja dropdown
    public void selectOperation(String operation) {
        new Select(operationSelect).selectByVisibleText(operation);
    }

    // Variantas B: jei UI naudoja atskirus mygtukus
    public void clickPlus() {
        plusButton.click();
    }

    public void clickMinus() {
        minusButton.click();
    }

    public void clickMultiply() {
        multiplyButton.click();
    }

    public void clickDivide() {
        divideButton.click();
    }

    // Variantas C: jei mygtukai turi tik simbolį (+, -, *, /), bet ne id
    // Universalus metodas - randa mygtuką pagal tekstą
    public void clickOperation(String symbol) {
        driver.findElement(By.xpath("//button[text()='" + symbol + "']")).click();
    }

    // ===== VEIKSMAI =====

    public void clickCalculate() {
        calculateButton.click();
    }

    public void clickClear() {
        clearButton.click();
    }

    // ===== REZULTATAS =====

    public String getResult() {
        // Jei rezultatas yra input lauke - keisk į getAttribute("value")
        return resultField.getText();
    }
}

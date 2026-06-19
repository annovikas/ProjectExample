package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegistrationPage extends BasePage {

    @FindBy(name = "username")
    private WebElement usernameInput;

    @FindBy(name = "email")
    private WebElement emailInput;

    @FindBy(name = "password")
    private WebElement passwordInput;

    @FindBy(name = "passwordConfirm")
    private WebElement confirmPasswordInput;

    @FindBy(css = "form[action='/register'] button[type='submit']")
    private WebElement registerButton;

    public RegistrationPage(WebDriver driver) {
        super(driver);
    }

    public void typeUsername(String username) {
        usernameInput.sendKeys(username);
    }

    public void typeEmail(String email) {
        emailInput.sendKeys(email);
    }

    public void typePassword(String password) {
        passwordInput.sendKeys(password);
    }

    public void typeConfirmPassword(String confirmPassword) {
        confirmPasswordInput.sendKeys(confirmPassword);
    }

    public void clickRegisterButton() {
        registerButton.click();
    }

    public void registerAs(String username, String email, String password, String confirmPassword) {
        typeUsername(username);
        typeEmail(email);
        typePassword(password);
        typeConfirmPassword(confirmPassword);
        clickRegisterButton();
    }
}
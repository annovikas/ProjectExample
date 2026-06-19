package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    @FindBy(name = "username")
    private WebElement usernameInput;

    @FindBy(name = "password")
    private WebElement passwordInput;

    @FindBy(css = "form[action='/loginUser'] button[type='submit']")
    private WebElement loginButton;

    @FindBy(css = "form[action='/register'] button[type='submit']")
    private WebElement registerButton;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void typeUsername(String username) {
        usernameInput.sendKeys(username);
    }

    public void typePassword(String password) {
        passwordInput.sendKeys(password);
    }

    public void clickLoginButton() {
        loginButton.click();
    }

    public void clickRegisterButton() {
        registerButton.click();
    }

    public void loginAs(String username, String password) {
        typeUsername(username);
        typePassword(password);
        clickLoginButton();
    }
}
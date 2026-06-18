package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class RecordPage extends BasePage {

    // Locator'ius pakeisk pagal egzamino aplikaciją
    @FindBy(css = "#title")
    private WebElement titleInput;

    @FindBy(css = "#content")
    private WebElement contentInput;

    @FindBy(css = "button#save")
    private WebElement saveButton;

    @FindBy(css = "#search")
    private WebElement searchInput;

    @FindBy(css = "button#searchButton")
    private WebElement searchButton;

    @FindBy(css = ".record-row")
    private List<WebElement> recordRows;

    public RecordPage(WebDriver driver) {
        super(driver);
    }

    public void typeTitle(String title) {
        titleInput.clear();
        titleInput.sendKeys(title);
    }

    public void typeContent(String content) {
        contentInput.clear();
        contentInput.sendKeys(content);
    }

    public void clickSaveButton() {
        saveButton.click();
    }

    public void typeSearch(String query) {
        searchInput.clear();
        searchInput.sendKeys(query);
    }

    public void clickSearchButton() {
        searchButton.click();
    }

    public int getRecordsCount() {
        return recordRows.size();
    }

    public boolean recordExists(String title) {
        for (WebElement row : recordRows) {
            if (row.getText().contains(title)) {
                return true;
            }
        }
        return false;
    }

    public void clickEditByTitle(String title) {
        driver.findElement(By.xpath(
                "//tr[contains(.,'" + title + "')]//button[contains(@class,'edit')]"
        )).click();
    }

    public void clickDeleteByTitle(String title) {
        driver.findElement(By.xpath(
                "//tr[contains(.,'" + title + "')]//button[contains(@class,'delete')]"
        )).click();
    }
}

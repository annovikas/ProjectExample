package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class RecordPage extends BasePage {

    @FindBy(css = "table tbody tr")
    private List<WebElement> recordRows;

    public RecordPage(WebDriver driver) {
        super(driver);
    }

    public int getRecordsCount() {
        return recordRows.size();
    }

    public boolean recordExists(String num1, String operation, String num2, String result) {
        String xpath = String.format(
                "//table//tbody//tr[td[1]='%s' and td[2]='%s' and td[3]='%s' and td[4]='%s']",
                num1, operation, num2, result
        );
        return !driver.findElements(By.xpath(xpath)).isEmpty();
    }

    private void scrollAndClick(String xpath) {
        WebElement element = driver.findElement(By.xpath(xpath));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
        element.click();
    }

    public void clickEditByRecord(String num1, String operation, String num2) {
        String xpath = String.format(
                "//table//tbody//tr[td[1]='%s' and td[2]='%s' and td[3]='%s']//a[contains(text(),'Edit')]",
                num1, operation, num2
        );
        scrollAndClick(xpath);
    }

    public void clickDeleteByRecord(String num1, String operation, String num2) {
        String xpath = String.format(
                "//table//tbody//tr[td[1]='%s' and td[2]='%s' and td[3]='%s']//a[contains(text(),'Delete')]",
                num1, operation, num2
        );
        scrollAndClick(xpath);
    }

    public void clickShowByRecord(String num1, String operation, String num2) {
        String xpath = String.format(
                "//table//tbody//tr[td[1]='%s' and td[2]='%s' and td[3]='%s']//a[contains(text(),'Show')]",
                num1, operation, num2
        );
        scrollAndClick(xpath);
    }
}
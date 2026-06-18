import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class BaseTest {

    WebDriver driver;

    @BeforeEach
    void setUp() {
        ChromeOptions options = new ChromeOptions();
        // headless rezimas (jei reikia paleisti be langs):
        // options.addArguments("--headless=new");
        options.setAcceptInsecureCerts(true);
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();

        // EGZAMINE: pakeisk URL pagal aplikaciją
        driver.get("http://localhost:8080");
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }
}

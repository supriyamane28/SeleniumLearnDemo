package SeleniumDemo.SeleniumDemo;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.qameta.allure.Attachment;
import io.qameta.allure.Step;
import io.qameta.allure.testng.AllureTestNg;

@Listeners({AllureTestNg.class})
public class Sample4 {

    WebDriver driver;
    Logger log = LogManager.getLogger(Sample4.class);

    
    @Parameters("browser")
    @BeforeMethod
    public void setup(String browser) {

        log.info("Test starting on browser: " + browser);

        if (browser.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        }
        else if (browser.equalsIgnoreCase("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        }
        else if (browser.equalsIgnoreCase("edge")) {
            WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();
        }
        else {
            throw new IllegalArgumentException("Invalid browser: " + browser);
        }

        driver.manage().window().maximize();
    }

    @Test
    public void login() {

        openUrl("https://www.facebook.com");

        log.info("Typing email...");
        type(By.id("email"), "supriya2888.mane@gmail.com");

        log.info("Typing password...");
        type(By.id("pass"), "Test@12345");

        click(By.name("login"));

        // Assertion Example
        log.info("Validating page title...");
        Assert.assertTrue(driver.getTitle().contains("Facebook"), "Title mismatch!");
    }

    @Step("Opening URL: {url}")
    public void openUrl(String url) {
        driver.get(url);
    }

    @Step("Typing in element {locator}")
    public void type(By locator, String text) {
        driver.findElement(locator).sendKeys(text);
    }

    @Step("Clicking element {locator}")
    public void click(By locator) {
        driver.findElement(locator).click();
    }

    @Attachment(value = "Screenshot on Failure", type = "image/png")
    public byte[] captureScreenshot() {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            log.error("Test Failed: " + result.getName());
            captureScreenshot();
        }

        driver.quit();
    }
    
}

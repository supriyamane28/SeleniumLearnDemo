

package SeleniumDemo.SeleniumDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Sample2 {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        // Setup Firefox driver using WebDriverManager
        WebDriverManager.firefoxdriver().setup();
        driver = new FirefoxDriver();
    }

    @Test
    public void login() {
        driver.get("https://www.facebook.com");
        driver.findElement(By.id("email")).sendKeys("supriya2888.mane@gmail.com");
        driver.findElement(By.id("pass")).sendKeys("Test@12345");
        driver.findElement(By.name("login")).click();
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}


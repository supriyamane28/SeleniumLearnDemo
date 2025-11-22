package SeleniumDemo.SeleniumDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class Sample1 {
	
	
	//static WebDriver driver=new ChromeDriver();
	static WebDriver driver=new FirefoxDriver();
	@Test
	public static void login()
	{
		driver.get("https://www.facebook.com");
		driver.findElement(By.id("email")).sendKeys("supriya2888.mane@gmail.com");
		driver.findElement(By.id("pass")).sendKeys("Test@12345");
		driver.findElement(By.name("login")).click();
		
	}

}

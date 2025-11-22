package SeleniumDemo.SeleniumDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Sample {

	static WebDriver driver=new ChromeDriver();
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		login();
		currenturl();
		gettitle();
		
		
	}
	public void register()
	{
        driver.get("https://www.facebook.com/r.php?entry_point=login");
		
		driver.findElement(By.name("firstname")).sendKeys("Supriya");
		driver.findElement(By.name("lastname")).sendKeys("Mane");
		
		var day=driver.findElement(By.id("day"));
		Select day1=new Select(day);
		day1.selectByVisibleText("25");
		
		var month=driver.findElement(By.id("month"));
		Select m1=new Select(month);
		m1.selectByVisibleText("Jan");
		
		var year=driver.findElement(By.id("year"));
		Select y1=new Select(year);
		y1.selectByVisibleText("2000");
		
		driver.findElement(By.xpath("//input[@type='radio' and @value='1']")).click();
		
		driver.findElement(By.name("reg_email__")).sendKeys("supriya2888.mane@gmail.com");
		driver.findElement(By.id("password_step_input")).sendKeys("Test@12345");
		
		driver.findElement(By.xpath("//button[@name='websubmit']")).click();
	}

	public static void login()
	{
		driver.get("https://www.facebook.com");
		driver.findElement(By.id("email")).sendKeys("supriya2888.mane@gmail.com");
		driver.findElement(By.id("pass")).sendKeys("Test@12345");
		driver.findElement(By.name("login")).click();
		
	}
	
	public static void currenturl()
	{
		var url=driver.getCurrentUrl();
		System.out.print(url);
	}
	
	
	public static void gettitle()
	{
		var title=driver.getTitle();
		System.out.println(title);
	}
}

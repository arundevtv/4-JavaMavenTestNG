package crossBrowserParallel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class CossBrowserParallely {
	WebDriver driver;
	
	@BeforeMethod
	@Parameters({"Browser"})
	public void Initialisation(String browser)
	{
		if(browser.equalsIgnoreCase("chrome"))
		{
		driver=new ChromeDriver();
		}
		else if (browser.equalsIgnoreCase("edge")) {
		driver=new EdgeDriver();
		}
		else if (browser.equalsIgnoreCase("firefox")) {
		driver=new FirefoxDriver();
		}
		
//		driver.manage().window().maximize();	
	}
	
	@Test(priority=0)
	public void LoginTest() throws InterruptedException {
		driver.get("http://www.saucedemo.com/v1/index.html");
		Thread.sleep(2500);
		driver.findElement(By.id("user-name")).sendKeys("username1");
		Thread.sleep(2500);
		driver.findElement(By.id("password")).sendKeys("password1");
		Thread.sleep(2500);
		driver.findElement(By.id("login-button")).click();
		Thread.sleep(2500);
		
	}
	
	@AfterMethod
	public void Test() throws InterruptedException {
		System.out.println("Test");
		driver.quit();
	}
	


}

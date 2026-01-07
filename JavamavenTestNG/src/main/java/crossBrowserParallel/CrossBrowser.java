package crossBrowserParallel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


public class CrossBrowser {
	
	WebDriver driver;
	
	@BeforeMethod
	@Parameters({"Browser"})
	public void mInitialisation(String browser)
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
		driver.manage().window().maximize();	
	}
	
	
	@Test
	public void LoginTest() {
		driver.get("http://www.saucedemo.com/v1/index.html");
		driver.findElement(By.id("user-name")).sendKeys("username1");
		driver.findElement(By.id("password")).sendKeys("password1");
		driver.findElement(By.id("login-button")).click();
		//driver.quit();
	}
	
	@AfterMethod
	public void Test() throws InterruptedException {
		System.out.println("Test");
		driver.quit();
	}

}

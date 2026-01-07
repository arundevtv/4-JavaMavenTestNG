package dataProvider;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class TestNew {
	WebDriver driver;
	
	@Test(dataProvider ="creds" )
	public void loginpagetest(String uname,String pwd)
	{	
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.saucedemo.com/");
	driver.findElement(By.name("user-name")).sendKeys("username");
	driver.findElement(By.name("password")).sendKeys("password");
	driver.findElement(By.name("login-button")).click();
	driver.close();
	
	}
	
	@DataProvider(name="creds", parallel = true)
	public Object[] [] logincreds(){	
		Object[] [] data=new Object[2][2];
		data[0][0]="email1@gmail.com";
		data[0][1]="p@ssword1";
		data[1][0]="email2@gmail.com";
		data[1][1]="p@ssword2";	
		return data;
		
	}
	
	

}

package parameterisation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderMethod {
	
	@Test(dataProvider = "testdata")//അവിടെ ഡാറ്റ പ്രൊവൈഡർ നെയിം ഈക്വൽ ടു എന്ന് പറഞ്ഞ് 
	//എന്ത് പേരാണോ നൽകിയത് ആ പേരാണ് ഇവിടെ നൽകേണ്ടത്.
	public void SwagLabsLogin(String email,String pwd)
	{
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/v1/index.html");
		driver.findElement(By.id("user-name")).sendKeys(email);
		driver.findElement(By.id("password")).sendKeys(pwd);
		driver.findElement(By.id("login-button")).click();
		String HomePageURL="https://www.saucedemo.com/v1/inventory.html";
		
		try {
		    Assert.assertEquals(HomePageURL, driver.getCurrentUrl());
		}
		
		
		finally {
		    driver.close();  // Ensures the browser closes even if the assertion fails
		}
		
		
	}

	@DataProvider(name="testdata")
	public Object[][] credentials() {//റിട്ടേൺ ചെയ്യുന്നത് ഒരു ഒബ്ജക്റ്റ് array  
		//ആയതുകൊണ്ട് റിട്ടേൺ ടൈപ്പ് ഒബ്ജക്റ്റ് array  നൽകണം
		
		Object[][] usercredentials=new Object[3][2];
		//invalid credentials
		usercredentials[0][0]="firstemail@gmail.com";
		usercredentials[0][1]="firstpassword";
		//valid credentials
		usercredentials[1][0]="standard_user";
		usercredentials[1][1]="secret_sauce";
		//invalid credentials
		usercredentials[2][0]="Thirdemail@gmail.com";
		usercredentials[2][1]="Thirdpassword";
		return usercredentials;
		
		
	}

}

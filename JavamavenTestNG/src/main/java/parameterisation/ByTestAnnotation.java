package parameterisation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


public class ByTestAnnotation {
	
/*ഒരു ക്ലാസിനുള്ളിൽ @Test  ഉള്ള ഒരു മെത്തേഡും ഇല്ലെങ്കിൽ അതിന് Testng.xml ഫയൽ   
 * ക്രിയേറ്റ് ചെയ്യുമ്പോൾ അതിൽ ക്ലാസ് ഒന്നും കാണിക്കില്ല.	
 */
/*@Parameters എന്ന അന്നൊറ്റഷൻ   @Test ന് താഴെ നൽക്കുക അതിൽ ഇതുപോലെ Testng.xml 
 * ഫയലിൽ നൽകിയ പരാമീറ്റർ നെയിമുകൾ കോമ ഇട്ട് നൽകുക	
 */
	@Test
	@Parameters({"username","password"})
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
/*ഇത് ഇവിടെ നിന്ന് അല്ല റൺ ചെയ്യേണ്ടത് ടെസ്റ്റ് ParameterisationByTestAnnotation.xml  
 * ഫയലിൽ നിന്നുകൊണ്ട് ടെസ്റ്റ്ng.xml  ഫയൽ ആയാണ് റൺ ചെയ്യേണ്ടത് കാരണം ഇവിടെ 
 * വാല്യൂസ് Testng.xml  ഫയലിൽ നിന്നാണ് കൊടുക്കുന്നത്.
 */
		
/*ഇവിടെ ശ്രദ്ധിക്കേണ്ട കാര്യങ്ങൾ @Test  എന്നതിന് താഴെയായി @Parameters എന്ന aനോട്ടേഷൻ 
 * നൽകണം അതിനുള്ളിൽ എഗ്.@Parameters({"username","password"}).
 *  Testng.xml  ഫയലിൽ നിന്ന് ഏതൊക്കെ വാല്യൂ കൾ ആണ് പാസ് ചെയ്യുന്നത് അതിന് അവിടെ 
 * നൽകിയിരിക്കുന്ന പേര് എന്താണോ അത് തന്നെ ഇവിടെയും നൽക്കണം.		
 */
		
}
}

package assertions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HardAssertion {
	
	WebDriver driver;

	@BeforeMethod
	public void setUp() throws InterruptedException {
	driver=new ChromeDriver();
	driver.get("https://www.saucedemo.com/");
	driver.manage().window().maximize();
	Thread.sleep(1000);
	}
	//Hard Assertion
	@Test
	public void AssertionTitleAndLoginButtonDisplayTest() {
		String actualTitle=driver.getTitle();
		String expectedTitle="Swag Labss"; //intentionally failed.
		Assert.assertEquals(actualTitle, expectedTitle);//intentionaly failing assertion
/*ഇവിടെ ഹാർഡ് Assertion  ഫെയിൽ ആകുന്നു അപ്പോൾ അസേഷൻ സ്റ്റേറ്റ്മെൻറ് കഴിഞ്ഞുള്ള 
 * സ്റ്റേറ്റ്മെന്റുകൾ ഒന്നും വർക്ക് ചെയ്യുകയില്ല. ആ ലൈനിൽ വെച്ച് ടെർമിനേറ്റ് ചെയ്യുന്നു. 
 * ആ ടെസ്റ്റ് മെത്തേഡ് നു ശേഷമുള്ള ടെസ്റ്റ് മെത്തേഡ് ആയിരിക്കും പിന്നെ  വർക്ക് ചെയ്യുക.		
 */
		System.out.println("will not work");
		Assert.assertEquals(driver.findElement(By.id("login-button")).isDisplayed(), true);
		
		}
	
	@AfterMethod
	public void teardown()
	{
		driver.close();
		
	}
	
	

}

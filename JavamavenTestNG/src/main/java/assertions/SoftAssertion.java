package assertions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertion {
	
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
	public void SoftAssertTitleAndLoginButtonDisplayTest() {
		String actualTitle=driver.getTitle();
		String expectedTitle="Swag Labss"; 
		
		SoftAssert obj=new SoftAssert();// Soft Assertion നു ഒരു ഒബ്ജക്റ്റ് ക്രീറ്റ ചെയ്യുന്നു.
		obj.assertEquals(actualTitle, expectedTitle);//Assert.  എന്ന് വിളിക്കുന്നതിന്‌ പകരം 
		//ആ ഒബ്ജക്റ്റ് (obj) ഉപയോഗിച്ച് വിളിക്കുന്നു./intentially failing.
		
/*ഇവിടെ Soft Assertion  ഫെയിൽ ആയാലും അസേഷൻ സ്റ്റേറ്റ്മെൻറ് കഴിഞ്ഞുള്ള 
 * സ്റ്റേറ്റ്മെന്റുകൾ എല്ലാം വർക്ക്  ചെയ്യും .
 * സോഫ്റ്റ് അസ്സെർഷൻ ഉപയോഗിച്ചിട്ടുണ്ടെങ്കിൽ അവസാനം obj.assertAll(); നല്കണം  .		
 */
		
		System.out.println("it will  work");
		obj.assertEquals(driver.findElement(By.id("login-button")).isDisplayed(), false);//intentially failing.
		System.out.println("it will also  work");
		obj.assertAll();
		}
	
	@AfterMethod
	public void teardown()
	{
		driver.close();	
	}

}

/*ഒന്നിൽ കൂടുതൽ സോഫ്റ്റ് Assertion ഉപയോഗിച്ചിട്ടുണ്ടെങ്കിൽ എല്ലാ സോഫ്റ്റ് Assertion നുകളും 
 * സക്സസ് ആയാൽ മാത്രമേ ആ ടെസ്റ്റ് 
 * സക്സസ് ആയി വരുകയുള്ളൂ. ഏതെങ്കിലും ഒന്ന് പരാജയപ്പെട്ടാൽ ആ ടെസ്റ്റ് പരാജയപ്പെട്ടതായി കാണിക്കും */

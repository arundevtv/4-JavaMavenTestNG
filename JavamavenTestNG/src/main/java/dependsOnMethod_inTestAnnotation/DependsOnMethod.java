package dependsOnMethod_inTestAnnotation;

import org.testng.annotations.Test;

public class DependsOnMethod {
	
	@Test
	public void loginTest()
	{
	int a=10/0; //intentialy failing login test case.so if login method doesnot work its
	//dependent test methods will not work.
	System.out.println("loginTest");
	}
	@Test(dependsOnMethods = {"loginTest"})
	public void searchProductTest()
	{
	System.out.println("searchProductTest");
	}
	
	@Test(dependsOnMethods = {"loginTest"})
	public void addToCartTest()
	{
	System.out.println("addToCart Test");
	}
	@Test(dependsOnMethods = {"loginTest"})
	public void paymentTest()
	{
	System.out.println("payment Test");
	}
/*ഇവിടെ ഒരു ടെസ്റ്റ് മെത്തേഡ്  (loginTest())   പർപ്പസ് ഫുള്ളി ഫെയിൽ ആക്കി  ആ ടെസ്റ്റ് മെത്തേഡിനെ ഡിപെൻഡ് 
 * ചെയ്യുന്ന മറ്റു ടെസ്റ്റ് മെത്തേഡുകൾ ഒന്നും തന്നെ വർക്ക് ചെയ്യുകയില്ല.
 * (dependsOnMethods = {"loginTest"})  ഇങ്ങനെ നക്കിയ ഒരു മേത്തോട് ഉം വർക്ക് ചെയ്യില്ല.
 */

}

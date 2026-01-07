package alwaysRun_inTestAnnotation;

import org.testng.annotations.Test;

public class AlwaysRun {
	
	@Test
	public void loginTest1()
	{
	int a=10/0; //intentialy failing login test case.so if login method doesnot work its
	//dependent test methods will not work.But here AddToCart Test3 will work.it have alwaysRun.
	System.out.println("loginTest1");
	}
	@Test(dependsOnMethods = {"loginTest1"})
	public void searchProductTest()
	{
	System.out.println("searchProductTest2");
	}
	
	@Test(dependsOnMethods = {"loginTest1"},alwaysRun = true)
	public void addToCartTest()
	{
	System.out.println("addToCart Test3");
	}
	@Test(dependsOnMethods = {"loginTest1"})
	public void paymentTest()
	{
	System.out.println("payment Test4");
	}
/*ഇവിടെ ഒരു ടെസ്റ്റ് മെത്തേഡ്  (loginTest())   പർപ്പസ് ഫുള്ളി ഫെയിൽ ആക്കി.  
 * ആ ടെസ്റ്റ് മെത്തേഡിനെ ഡിപെൻഡ് ചെയ്യുന്ന മറ്റു ടെസ്റ്റ് മെത്തേഡുകൾ ഒന്നും തന്നെ വർക്ക് ചെയ്യുകയില്ല.
 *(dependsOnMethods = {"loginTest1 "})  ഇങ്ങനെ നൽകിയ  ഒരു മേത്തോട് ഉം വർക്ക് ചെയ്യില്ല. 
 *പക്ഷേ അതിനുശേഷം alwaysRun = true എന്ന് നൽകിയിട്ടുണ്ടെങ്കിൽ ആ മെത്തേഡ് എന്തുവന്നാലും റൺ ചെയ്തിരിക്കും.
 * ലോഗിൻ ടെസ്റ്റിന് ഡിപെൻഡ് ചെയ്യുന്നതാണെങ്കിൽ പോലും, ലോഗിൻ ടെസ്റ്റ് വർക്ക് ചെയ്യുന്നില്ലെങ്കിൽ പോലും 
 * ഈ മെത്തേഡ് വർക്ക് ചെയ്യും.അതായതു ഡിപെൻഡ്സ് ഓൺ atribute നേതാക്കൾ പ്രിയോറിറ്റി alwaysRun = true ആണു .	
 */

	

}

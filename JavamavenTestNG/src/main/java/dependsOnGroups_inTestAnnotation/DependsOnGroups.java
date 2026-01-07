package dependsOnGroups_inTestAnnotation;

import org.testng.annotations.Test;

public class DependsOnGroups {
	
	@Test(groups= {"group1"})
	public void loginTest1()
	{
		
	System.out.println("loginTest1");
	}
	
	@Test(groups= {"group1"})
	public void Forgetpassowrd2()
	{
		int i=10/0;
	System.out.println("ForgetpassowrdTest2");
	}
	
	
	@Test(groups= {"group2"})
	public void searchProductTest3()
	{
	System.out.println("searchProductTest3");
	}
	
		
	@Test(dependsOnGroups= {"group1"})
	public void addToCartTest4()
	{
	System.out.println("addToCart Test4");
	}
	
	@Test(dependsOnGroups= {"group1"})
	public void paymentTest5()
	{
	System.out.println("payment Test5");
	}
	
	@Test(dependsOnGroups= {"group2"})
	public void LogoutTest6()
	{
	System.out.println("LogoutTest6");
	}
/*ഇവിടെ "group1" ഇൽ  ഉൾപ്പെട്ട ഒരു ടെസ്റ്റ് കേസ് അല്ലെങ്കിൽ ടെസ്റ്റ് മെത്തേഡ് പർപ്പസ് ഫുള്ളി ഫെയിൽ
 *  ചെയ്യിക്കുന്നുണ്ട്. ഇവിടെ ഫോർഗെറ്റ് പാസ്സ്‌വേർഡ് എന്ന ടെസ്റ്റ് മെത്തേഡ് ഫെയിൽ ചെയ്യിക്കുന്നു.
 *   അപ്പോൾ ആ ഗ്രൂപ്പിനെ ഡിപെൻഡ് ചെയ്യുന്ന ഒരു ടെസ്റ്റ് മെത്തേഡുകളും വർക്ക് ചെയ്യില്ല. 
 *   അവയെല്ലാം സ്കിപ്പ് ചെയ്തു പോകുന്നു. അതായത് (dependsOnGroups= {"group1"}) നൽകിയിട്ടുള്ള 
 *   എല്ലാ ടെസ്റ്റ് മെത്തേഡുകളും സ്കിപ്പ് ചെയ്തു പോകും. ഇവിടെ "group1" ൽ ഉൾപ്പെടുന്ന രണ്ട് ടെസ്റ്റ് 
 *   മെത്തേഡുകൾ ഉണ്ട്.  "group1" ലെ എല്ലാ ടെസ്റ്റ് മെത്തേഡുകളും സക്സസ് ആണെങ്കിൽ മാത്രമേ 
 *   (dependsOnGroups= {"group1"}) എന്ന ടെസ്റ്റ് മെത്തേഡുകൾ വർക്ക് ചെയ്യുകയുള്ളൂ.
 *   "group1" ലെ  ഏതെങ്കിലും ഒരു ടെസ്റ്റ് മെത്തേഡ് ഫെയിൽ ആയാൽ  അതിനെ ഡിപെൻഡ് 
 *   ചെയ്യുന്ന ടെസ്റ്റ് മേത്തടുകൾ  ഒന്നും വർക്ക് ചെയ്യില്ല.
 */

}

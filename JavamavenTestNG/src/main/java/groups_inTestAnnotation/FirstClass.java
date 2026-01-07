package groups_inTestAnnotation;

import org.testng.annotations.Test;

public class FirstClass {
	
	
//@Test nullil 	@Test(groups= {"smoke"}) ingane nalkanam.
	
	@Test(groups= {"smoke"})
	public void TestMethod1()
	{
		System.out.println("Test1-Smoke");
		
	}
	 //ee Test "smoke" lum "regression" ilum work aakanam.
	@Test(groups= {"smoke","regression"})
	public void TestMethod2()
	{
		System.out.println("Test2-Smoke,Regression");
		
	}
	
	
//ഒരു ഗ്രൂപ്പിൽ മാത്രമേ ഉൾപ്പെടുന്നുള്ളൂ എങ്കിൽ വേണമെങ്കിൽ 
//	നമ്മൾക്ക് കേളി ബ്രാക്കറ്റ് ഇല്ലാതെയും കൊടുക്കാം.എങ്കിലും കേളി ബ്രാക്കറ്റ് നിൽക്കുന്നതാണ് സ്റ്റാൻഡേർഡ്,
	@Test(groups= "regression")
	public void TestMethod3()
	{
		System.out.println("Test3-Regression");
		
	}
	@Test(groups= {"smoke"})
	public void TestMethod4()
	{
		System.out.println("Test4-Smoke");
		
	}
	


}

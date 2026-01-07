package enableClassLevel_inTestAnnotation;

import org.testng.annotations.Test;

public class FirstClass {

	
	@Test
	public void TestMethod1()
	{
		System.out.println("Test1");
		
	}
	
	/*ട്രൂ കൊടുത്താൽ ആ മെത്തേഡ് വർക്ക് ചെയ്യും യഥാർത്ഥത്തിൽ ട്രൂ കൊടുക്കേണ്ട
	 *  ആവശ്യമില്ല മാത്രം കൊടുക്കുന്നത് പോലെ തന്നെയാണ് ഇതിൻറെ ഫലം
	 */
	@Test(enabled=true) //
	public void TestMethod2()
	{
		System.out.println("Test2");
		
	}
	@Test(enabled=false)//ഫാൾസ് കൊടുത്താൽ ആ മെത്തേഡ് വർക്ക് ചെയ്യില്ല
	public void TestMethod3()
	{
		System.out.println("Test3");
		
	}
	@Test
	public void TestMethod4()
	{
		System.out.println("Test4");
		
	}
}

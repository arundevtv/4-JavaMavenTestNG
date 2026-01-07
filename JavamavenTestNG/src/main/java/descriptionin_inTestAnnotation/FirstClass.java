package descriptionin_inTestAnnotation;

import org.testng.annotations.Test;

public class FirstClass {
	
	@Test(description = "This is First Test Method")
	public void TestMethod1()
	{
		System.out.println("Test1");
		
	}
	 //ee Test "smoke" lum "regression" ilum work aakanam.
	@Test(description = "This is Second Test Method")
	public void TestMethod2()
	{
		System.out.println("Test2");
		
	}
	
	


}

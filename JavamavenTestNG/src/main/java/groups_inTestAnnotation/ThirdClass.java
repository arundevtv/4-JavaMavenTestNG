package groups_inTestAnnotation;

import org.testng.annotations.Test;

public class ThirdClass {

	//Priority with groups two test classes working together.

	
	@Test(priority=5,groups= {"smoke"})
	public void TestMethod5()
	{
		System.out.println("Test5-Smoke/priority=5-ThirdClass");
		
	}
	@Test(priority=6,groups= {"smoke","sanity"})
	public void TestMethod6()
	{
		System.out.println("Test6-Smoke,Sanity/priority=6-ThirdClass");
		
	}
	@Test(priority=1,groups= {"smoke"})
	public void TestMethod7()
	{
		System.out.println("Test7-Smoke/priority=1-ThirdClass");
		
	}
	@Test(priority=8,groups= {"sanity"})
	public void TestMethod8()
	{
		System.out.println("Test8-Sanity/priority=8-ThirdClass");
		
	}

}

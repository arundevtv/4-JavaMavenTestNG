package groups_inTestAnnotation;

import org.testng.annotations.Test;

public class SecondClass {

//Priority with groups two test classes working together.
	
	@Test(priority=4,groups= {"smoke"})
	public void TestMethod1()
	{
		System.out.println("Test1-Smoke/priority=4-SecondClass");
		
	}
	@Test(priority=3,groups= {"smoke","sanity"})
	public void TestMethod2()
	{
		System.out.println("Test2-Smoke,Sanity/priority=3-SecondClass");
		
	}
	@Test(priority=2,groups= {"smoke"})
	public void TestMethod3()
	{
		System.out.println("Test3-Smoke/priority=2-SecondClass");
		
	}
	@Test(priority=1,groups= {"sanity"})
	public void TestMethod4()
	{
		System.out.println("Test4-Sanity/priority=1-SecondClass");
		
	}

}

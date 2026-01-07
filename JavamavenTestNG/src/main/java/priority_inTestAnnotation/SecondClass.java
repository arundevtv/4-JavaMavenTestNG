package priority_inTestAnnotation;

import org.testng.annotations.Test;

public class SecondClass {
	
	@Test(priority=4)
	public void TestMethod1()
	{
		System.out.println("Test1");
		
	}
	@Test(priority=3)
	public void TestMethod2()
	{
		System.out.println("Test2");
		
	}
	@Test(priority=2)
	public void TestMethod3()
	{
		System.out.println("Test3");
		
	}
	@Test(priority=1)
	public void TestMethod4()
	{
		System.out.println("Test4");
		
	}

}

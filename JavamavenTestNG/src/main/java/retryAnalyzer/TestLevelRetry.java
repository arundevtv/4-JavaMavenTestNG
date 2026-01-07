package retryAnalyzer;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TestLevelRetry {
	
	SoftAssert sassert=new SoftAssert();
	
	@Test(retryAnalyzer = MyRetryAnalyzer.class)
	public void TestMethod1()
	{
		System.out.println("Test1-FirstClass");
		boolean flag1=false;
		Assert.assertEquals(flag1, true);
	//	Assert.fail();


	}
	@Test(retryAnalyzer = MyRetryAnalyzer.class)
	public void TestMethod2()
	{

		System.out.println("Test2-FirstClass");

	}
	
	

}

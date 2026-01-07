package skipTestCases;

import org.testng.SkipException;
import org.testng.annotations.Test;

public class SkipTests {
	@Test
	public void loginTest1()
	{
	System.out.println("loginTest1");
	}
	@Test
	public void searchProductTest()
	{
	System.out.println("searchProductTest2");
	throw new SkipException("skipping");
	}
	
	@Test
	public void addToCartTest()
	{
	System.out.println("addToCart Test3");
	}
	@Test
	public void paymentTest()
	{
	System.out.println("payment Test4");
	}

}

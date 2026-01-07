package beforAfter_Class_Test_Method;


import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class FirstClass {
	
	@BeforeSuite
	public void print0() 
	{
		System.out.println("@BeforeSuite");
	}
	
	@AfterSuite
	public void print00() 
	{
		System.out.println("@AfterSuite");
	}
	
	@BeforeTest
	public void print1()
	{
		System.out.println("@BeforeTest");
	}
	
	@AfterTest
	public void print2()
	{
		System.out.println("@AfterTest");
	}
	
	@BeforeClass
	public void print3()
	{
		System.out.println("@BeforeClass");
	}
	
	@AfterClass
	public void print4()
	{
		System.out.println("@AfterClass");
	}
	
	@BeforeMethod
	public void print5()
	{
		System.out.println("@BeforeMethod");
	}
	
	@AfterMethod
	public void print6()
	{
		System.out.println("@AfterMethod");
	}
	
	@Test
	public void test1() 
	{
		System.out.println("Tset1");
	}
	
	@Test
	public void test2() 
	{
		System.out.println("Tset2");
	}
	
/*ഇത് ഇതിൻറെ Testng.xml (BeforAfterMethods .xml ) ഫയൽ വച്ച് റൺ ചെയ്യുക 
അപ്പോഴാണ് ഇതിൻറെ ഔട്ട്പുട്ട് ശരിക്കും മനസ്സിലാക്കാൻ സാധിക്കുക. */	

}

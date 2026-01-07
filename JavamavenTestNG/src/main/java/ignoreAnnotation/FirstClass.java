package ignoreAnnotation;

import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

//@Ignore  ഇത് എപ്പോഴും class  നു മുകളിലായി nalkiyal full class ഇഗ്നോർ ചെയ്യപ്പെടും.
public class FirstClass {
	@Test
	public void TestMethod1()
	{
		System.out.println("Test1");
		
	}
	
	@Ignore //@Ignore ഇത് എപ്പോഴും @Test  നു മുകളിലായി നൽകണം. 
	//ഇത് നൽകിയ ടെസ്റ്റ് മെത്തേഡ് വർക്ക് ചെയ്യില്ല. ഇഗ്നോർ ചെയ്യപ്പെടും.
	@Test
	public void TestMethod2()
	{
		System.out.println("Test2");
		
	}
	@Test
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

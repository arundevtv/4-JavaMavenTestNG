package invocationCount_inTestAnnotation;

import org.testng.annotations.Test;

public class FirstClass {
	
/*ഇൻവിക്കേഷൻ കൗണ്ടിനുള്ളിൽ എത്രയാണോ കൗണ്ട് നൽകിയിരിക്കുന്നത് 
	അത്രയും വട്ടം ആ ടെസ്റ്റ് മെത്തേഡ് വർക്ക് ചെയ്യും*/
	
	@Test(invocationCount = 3)
	public void Testmethod()
	{
		System.out.println("repeat the test as per given count");
	}

}

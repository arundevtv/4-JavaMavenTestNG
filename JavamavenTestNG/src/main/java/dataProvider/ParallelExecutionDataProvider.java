package dataProvider;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ParallelExecutionDataProvider {
	
	@Test(dataProvider = "userData1")
	public void createUser(String firstname, String lastname, String username, int mobile) {
	System.out.println("Firstname is:" + firstname);
	System.out.println("Lastname is:" + lastname);
	System.out.println("Username is:" + username);
	System.out.println("Mobile is:" + mobile);
	System.out.println("\n");
	}
	
//Parallel=true ഇങ്ങനെ നൽകിയാൽ ഇത് പാരലൽ ആയി വർക്ക് ചെയ്യും
	@DataProvider(name = "userData1",parallel = true)
	public Object[][] provideUserData() {
	Object[][] data1 = {
	{"Tom", "Bob", "Tomy", 1234567890 },
	{"Tom1", "Bob1", "Tomy1", 1234567890 },
	{"Tom2", "Bob2", "Tomy2", 1234567890 },
	{"Tom3", "Bob3", "Tomy3", 1234567890 },
	{"Tom4", "Bob4", "Tomy4", 1234567890 }
	};
	return data1;
	}

}

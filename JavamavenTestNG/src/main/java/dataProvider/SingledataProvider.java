package dataProvider;

import java.lang.reflect.Method;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class SingledataProvider {
	
	@Test(dataProvider = "userData")
	public void createUser(String firstname, String lastname, String username, int mobile) {
	System.out.println("Firstname is:" + firstname);
	System.out.println("Lastname is:" + lastname);
	System.out.println("Username is:" + username);
	System.out.println("Mobile is:" + mobile);
	}
	
	
	
	
	@Test(dataProvider = "userData")
	public void updateUser(String email, String address) {
	System.out.println("Email is:" + email);
	System.out.println("Address is:" + address);
	}
	
	
	
	@DataProvider(name= "userData")
	public Object[][] provideUserData(Method method) {
	Object[][] data1= {{ "Tom", "Bob", "Tomy", 1234567890 } };
	Object[][] data2= {{ "sherif@gmail.com", "second street" } };
	String Methodname=method.getName();
	if(Methodname.equals("createUser"))
	{
	return data1;
	}
	else if(Methodname.equals("updateUser")) 
	{
		return data2;
	}
	else {
		Object[][] data3= {{ "No Method match", "No Method match" } };
		return data3;
	}
	}
	


}

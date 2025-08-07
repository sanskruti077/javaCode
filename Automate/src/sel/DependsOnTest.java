package sel;

import org.testng.annotations.Test;

public class DependsOnTest {
			
			@Test
			public void openBrowser () {
				System.out.println("The browser has opened");
				}
			
			@Test (dependsOnMethods = {"openBrowser"})
			public void signIn() {
			System.out.println("User has signedIn Successfully");}
			
			
			@Test (dependsOnMethods= {"signIn" })
			public void logout () {
			System.out.println("The user logged out successfully");
	 
		}
}
	 
	 


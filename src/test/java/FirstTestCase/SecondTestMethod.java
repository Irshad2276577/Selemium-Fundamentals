package FirstTestCase;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/*
 1 login
 2 Search
 3 logout
 4 login
 5 Advance Search
 6 logout
 */
public class SecondTestMethod {
	//WebDriver driver;
	
	@BeforeMethod
	void login() {
		System.out.println("Login");
	}
	
	@AfterMethod
	void logout() {
		System.out.println("logout");
	}
	
	@Test(priority=1)
	void search() {
		System.out.println("search");
	}
	
	@Test(priority=2)
	void advanceSearch() {
		System.out.println("advance search");
	}
	
}

package TestNG;

import org.testng.annotations.Test;

public class firstTest {
	@Test(priority=1)
	void openapp() {
		System.out.println("Open app");
	}
	
	@Test
	void Login() {
		System.out.println("Login App");
	}
	 
	@Test
	void Logout() {
		System.out.println("Logout App");
	}
}

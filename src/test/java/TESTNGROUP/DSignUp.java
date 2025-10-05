package TESTNGROUP;

import org.testng.annotations.Test;

public class DSignUp {
	@Test(priority=1, groups= {"regression"})
	void signupByEmail() { 
		System.out.println("email");
	} 
	
	@Test(priority=2, groups= {"regression"})
	void signupByFacebook() {
		System.out.println("fb");
	}
	
	@Test(priority=3, groups= {"regression"})
	void signupByTwitter() {
		System.out.println("twitter");
	}
}
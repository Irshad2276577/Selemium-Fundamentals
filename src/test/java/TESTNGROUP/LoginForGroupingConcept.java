package TESTNGROUP;

import org.testng.annotations.Test;

public class LoginForGroupingConcept {
	
	@Test(priority=1,groups= {"sanity"})
	void LoginByEmail() {
		System.out.println("email");
	}
	@Test(priority=2, groups= {"sanity"})
	void LoginByFacebook() {
		System.out.println("fb");
	}
	@Test(priority=3, groups= {"sanity"})
	void LoginByTwitter() {
		System.out.println("twitter");
	}

}

package TESTNGROUP;

import org.testng.annotations.Test;

public class payment {
	@Test(priority=1,groups= {"sanity","regression","functional"})
	void paymentInRupees() {
	System.out.println("rupees");	
	}
	@Test(priority=2,groups= {"sanity","regression","functional"})
	void paymentInDollars() {
		System.out.println("dollars");
	}
}

package TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependancyMethod {
	@Test(priority=1)
	void openApp() {
		Assert.assertTrue(true);
	}
	@Test(priority=2, dependsOnMethods= {"openApp"})
	void login() {
		Assert.assertTrue(true);
	}
	@Test(priority=3, dependsOnMethods= {"login"})
	void search() {
		Assert.assertTrue(false);
	}
	@Test(priority=4,dependsOnMethods= {"login","search"})//1 or 2 it depend on requirment
	void advanceSearch() {
		Assert.assertTrue(true);
	}
	@Test(priority=4,dependsOnMethods= {"login"})
	void logout() {
		Assert.assertTrue(true);
	}
}

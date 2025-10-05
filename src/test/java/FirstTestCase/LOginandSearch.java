package FirstTestCase;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

/*
 1 Login
 2 Search
 3 advance search
 4 logout
 */
public class LOginandSearch {
	@BeforeClass
	void Login() {
		System.out.println("login");
	}
	@AfterClass
	void LogOut() {
		System.out.println("logout");
	}
	@Test(priority=0)
	void Search() {
		System.out.println("search");
	}
	@Test(priority=1)
	void advanceSearch() {
		System.out.println("advance search");
	}
}

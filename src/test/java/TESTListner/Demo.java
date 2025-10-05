package TESTListner;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Demo {
	WebDriver driver;
	
	@AfterClass
	void setup() {
		
	}
	@Test(priority=1)
	void getTitle() {
		 
	}
	
	
	@BeforeClass
	void tearDown() {
		driver.quit();
	}
}

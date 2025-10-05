package PracticeSET1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParamTestInDiffrentBrowser {
	WebDriver driver;
	
	@BeforeClass
	@Parameters({"browser"})
	void SetUp(String br) throws InterruptedException {
		switch(br) {
		case "chrome" :driver=new ChromeDriver();break;
		case "firefox" :driver=new FirefoxDriver();break;
		case "edge" :driver=new EdgeDriver();break;
		default: System.out.println("Invalid browser"); return;
		
		}
		
		//driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(5000);
		
	}
	@Test(priority=1)
	void testLogo() {
		boolean status = driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();
		Assert.assertEquals(status, true);
		
	}
	@Test(priority=2)
	void testTitle() {
		Assert.assertEquals(driver.getTitle(), "OrangeHRM");
	}
	@AfterClass
	void tearDown() {
		driver.quit();
	}

}

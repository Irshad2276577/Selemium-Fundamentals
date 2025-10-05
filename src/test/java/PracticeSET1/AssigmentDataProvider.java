package PracticeSET1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class AssigmentDataProvider {
	WebDriver driver;
	@BeforeClass
	void setUp() {
		driver=new ChromeDriver();
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
	}
	@Test(dataProvider="dp")
	void Login(String email,String password) throws InterruptedException {
		driver.findElement(By.xpath("//*[@id='input-email']")).clear();
		driver.findElement(By.xpath("//*[@id='input-email']")).sendKeys(email);

		driver.findElement(By.xpath("//*[@id='input-password']")).clear();
		driver.findElement(By.xpath("//*[@id='input-password']")).sendKeys(password);
		driver.findElement(By.xpath("//*[@value='Login']")).click();
		boolean status = driver.findElement(By.xpath("")).isDisplayed();
		if(status==true) {
			driver.findElement(By.xpath("")).click();
			Assert.assertEquals(status, true);
		}else {
			Assert.fail();
		}
	}
	@AfterClass
	void tearDown() {
		driver.quit();
	}
	
	@DataProvider(name="dp")
	Object[][] LoginData() {
		Object data[][]={
			{"irshad@gmail.com","test@123"},
			{"harry@gmail.com","test@123"},
			{"ram@gmail.com","test@q123"},
			{"dummi@gmail.com","testing"}
		};
		return data;
	}

}

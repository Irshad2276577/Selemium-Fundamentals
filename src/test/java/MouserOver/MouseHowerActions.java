package MouserOver;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHowerActions {
	//Mouse Over
	//Right click
	//double click
	//drag and drop
	public static void main(String[] args) throws InterruptedException {
		//1.mouse over action
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		
		WebElement fashion = driver.findElement(By.xpath("//button[@class='dropbtn']"));
		WebElement stores = driver.findElement(By.xpath("//div[@class='dropdown-content']//a[1]"));
		Actions act=new Actions(driver);
		Thread.sleep(5000);
		act.moveToElement(fashion).moveToElement(stores).click().build().perform();
	}

}

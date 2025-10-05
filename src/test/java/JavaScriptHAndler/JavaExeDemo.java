package JavaScriptHAndler;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaExeDemo {
	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		WebElement inputBox=driver.findElement(By.xpath("//input[@id='name']"));
		//alternative of sendKeys
		JavascriptExecutor exe=(JavascriptExecutor)driver;//we cant create object of jsexecutor because its an interface not a class
		exe.executeScript("arguments[0].setAttribute('value','John')", inputBox);
		
		
		WebElement radioBox=driver.findElement(By.xpath("//input[@id='male']"));
		exe.executeScript("arguments[0].click()", radioBox);
		
		//Scrolling
		
		
		
	}

}

package JavaScriptHAndler;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollHandlerE {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		
		WebElement element = driver.findElement(By.xpath("//a[@class='home-link']"));
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView()", element);
		
		WebElement pagi = driver.findElement(By.xpath("//h2[@class='title' and text()='Pagination Web Table']"));
		js.executeScript("arguments[0].scrollIntoView()", pagi);
		System.out.println(js.executeScript("return window.pageYOffset;"));
		
		//end of document or page 
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		System.out.println(js.executeScript("return window.pageYOffset;"));
		
		Thread.sleep(5000);
		js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
		System.out.println(js.executeScript("return window.pageYOffset"));
		
		//zoom-in and zoom-out
		js.executeScript("document.body.style.zoom='50%'");
		 
	}
}

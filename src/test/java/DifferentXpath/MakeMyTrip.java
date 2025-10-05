package DifferentXpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MakeMyTrip {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.makemytrip.com/");
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[@class='commonModal__close']")).click();
		driver.findElement(By.xpath("//label[@for='fromCity']")).click();
		WebElement element = driver.findElement(By.xpath("//input[@placeholder='From']"));
		element.clear();
		element.sendKeys("Mumbai");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[@class='makeFlex appendTop12  forHideundefined']")).click();
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//label[@for='toCity']")).click();
		WebElement toOption = driver.findElement(By.xpath("//input[@placeholder='To']"));
		toOption.clear();
		toOption.sendKeys("Delhi");
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[@class='makeFlex appendTop12  forHideundefined']")).click();
		
		
	}

}

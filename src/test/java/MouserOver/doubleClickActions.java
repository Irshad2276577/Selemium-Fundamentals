package MouserOver;

import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class doubleClickActions {
	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
//		WebElement box1 = driver.findElement(By.xpath("//*[@id='field1']"));
//		WebElement box2 =driver.findElement(By.xpath("//*[@id='field2']"));
//		WebElement box3 =driver.findElement(By.xpath("*[@id='HTML10']/div[1]/button"));
//		
//		box1.clear();
//		box1.sendKeys("Hello Irshad");
//		
//		Actions act=new Actions(driver);
//		act.doubleClick(box3).perform();
		
		WebElement box1 = driver.findElement(By.xpath("//*[@id='field1']"));
		WebElement box2 = driver.findElement(By.xpath("//*[@id='field2']"));
		WebElement box3 = driver.findElement(By.xpath("//*[@id='HTML10']/div/button"));

		box1.clear();
		box1.sendKeys("Hello Irshad");

		Actions act = new Actions(driver);
		act.doubleClick(box3).perform();
		//System.out.println(box2.getText());//result is fail or (empty space)
		//because geText method will capture only inner text therefor getText capture empty space
		//solution
		String attribute = box2.getAttribute("value");
		System.out.println(attribute);
		
		if(attribute.equals("Hello Irshad")){
			System.out.println("true");
		}else {
			System.out.println("false");
		}
		
	}
}

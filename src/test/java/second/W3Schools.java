package second;
import org.openqa.selenium.chrome.ChromeDriver; 
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.*;

public class W3Schools {
	public static void main(String[] args) throws InterruptedException{
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		String exceptedTitle = driver.getTitle();
		String actualTitle="Harry";
		if(actualTitle.equals(exceptedTitle)) {
			System.out.println("Passed!!!");
		}else {
			System.out.println("Failed!!!");
		}
		driver.findElement(By.id("name")).sendKeys("Irshad");
		driver.findElement(By.id("email")).sendKeys("it@gmail.com");
		driver.findElement(By.id("phone")).sendKeys("87925525221");
		driver.findElement(By.id("textarea")).sendKeys("Sangali");
		driver.findElement(By.xpath("//label[text()='Male']")).click();
		driver.findElement(By.xpath("//label[text()='Monday']")).click();
		WebElement dropCountryElement = driver.findElement(By.xpath("//select[@id='country']"));
		Select dropCountry=new Select(dropCountryElement);
		dropCountry.selectByVisibleText("India");
		
		WebElement multicolorSelector = driver.findElement(By.xpath("//select[@id='colors']"));
		Select colorSelector=new Select(multicolorSelector);
		if(colorSelector.isMultiple()) {
			colorSelector.selectByVisibleText("Red");
			colorSelector.selectByVisibleText("Blue");
			colorSelector.selectByVisibleText("Green");
		}
		
		WebElement sortedSelector = driver.findElement(By.xpath("//select[@id='animals']"));
		Select sortedList=new Select(sortedSelector);
		if(sortedList.isMultiple()) {
			sortedList.selectByVisibleText("Cat");
			sortedList.selectByVisibleText("Dog");
			sortedList.selectByVisibleText("Zebra");
		}
		
		WebElement searchBox = driver.findElement(By.xpath("//input[@class='wikipedia-search-input']"));
		searchBox.sendKeys("Harry");
		driver.findElement(By.xpath("//input[@class='wikipedia-search-button']")).click();
		driver.findElement(By.xpath("//button[@class='start']")).click();
		
		driver.findElement(By.xpath("//button[@id='alertBtn']")).click();
		driver.switchTo().alert().accept();
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//button[@id='confirmBtn']")).click();
		driver.switchTo().alert().dismiss();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.findElement(By.xpath("//button[@id='promptBtn']")).click();
		
		Alert inputBox = driver.switchTo().alert();
		inputBox.sendKeys("Irshad Tamboli");
		inputBox.accept();
		
		driver.findElement(By.id("input1")).sendKeys("This is first Projects");
		driver.findElement(By.id("btn1")).click();
		driver.findElement(By.id("input2")).sendKeys("This is second Projects");
		driver.findElement(By.id("btn2")).click();
		driver.findElement(By.id("input3")).sendKeys("This is third Projects");
		driver.findElement(By.id("btn3")).click();
		
		//1=way to handle browser switch.
//		driver.findElement(By.xpath("//button[text()='New Tab']")).click();
//		System.out.println(driver.getCurrentUrl());
//		String parentWindowId = driver.getWindowHandle();
//		Set<String> allWindows = driver.getWindowHandles();
//		for(String windowId:allWindows) {
//			if(!windowId.equals(parentWindowId)) {
//				driver.switchTo().window(windowId);
//				break;
//			}
//		}
//		System.out.println(driver.getCurrentUrl());
		
		//2=way to handle browser switch.
//		Set<String> allWindows = driver.getWindowHandles();
//		Iterator<String> allWindow = allWindows.iterator();
//		String parent = allWindow.next();
//		System.out.println("----Parent------");
//		System.out.println(driver.getCurrentUrl());
//		driver.switchTo().window(parent);
//		System.out.println("----Parent-------");
//		System.out.println(driver.getCurrentUrl());
//		String childWindow = allWindow.next();
//		driver.switchTo().window(childWindow);
//		System.out.println("-----child-------");
//		System.out.println(driver.getCurrentUrl());
//		
//		driver.switchTo().window(parent);
//		System.out.println(driver.getCurrentUrl());
		
//		List<WebElement> tRows = driver.findElements(By.xpath("//table[@name='BookTable']//th"));
//		List<WebElement> tCol = driver.findElements(By.xpath("//table[@name='BookTable']//tr"));
//		
//		for(int row=1;row<tRows.size();row++) {
//			for(int col=1;col<tCol.size();col++) {
//				 String text = driver.findElement(By.xpath("//table[@name='BookTable']//th["+row+"]//tr["+col+"]")).getText();
//				 System.out.println(text);
//			}
//		}
//		driver.quit();
		//static table 
//		List<WebElement> allRows = driver.findElements(By.xpath("//table[@name='BookTable']//tr"));
//
//		for (int rowIndex = 1; rowIndex < allRows.size(); rowIndex++) {
//		    // For each row, get all the columns (td)
//		    List<WebElement> columns = allRows.get(rowIndex).findElements(By.tagName("td"));
//
//		    for (int colIndex = 0; colIndex < columns.size(); colIndex++) {
//		        String cellText = columns.get(colIndex).getText();
//		        System.out.print(cellText + "    "); // Print with spacing
//		    }
//		    System.out.println(); // Newline after each row
//		}
		//dynamic table
//		List<WebElement> allRows = driver.findElements(By.xpath("//table[@id='taskTable']//tr"));
//
//		for (int rowIndex = 1; rowIndex < allRows.size(); rowIndex++) {
//		    List<WebElement> columns = allRows.get(rowIndex).findElements(By.tagName("td"));
//
//		    for (int colIndex = 0; colIndex < columns.size(); colIndex++) {
//		        String cellText = columns.get(colIndex).getText();
//		        System.out.print(cellText + "    ");
//		      }
//		    System.out.println();
//		}
//		driver.quit();		
	}
}

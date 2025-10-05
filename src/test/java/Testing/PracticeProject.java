package Testing;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PracticeProject {
	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		
		//take GUI Element is displaying or not
		boolean GUIElement = driver.findElement(By.xpath("//*[text()='GUI Elements']")).isDisplayed();
		System.out.println("Element is Displayed :"+GUIElement );
		
		//form
		driver.findElement(By.id("name")).sendKeys("Harry Potter");
		driver.findElement(By.id("email")).sendKeys("harry@gmail.com");
		driver.findElement(By.id("phone")).sendKeys("1234567890");
		driver.findElement(By.xpath("//*[@id='textarea']")).sendKeys("Pune");
		driver.findElement(By.xpath("//*[@id ='male' and @name='gender']")).isSelected();
		
		//MultiSelect CheckBox
		List<WebElement> checkBoxes = driver.findElements(By.xpath("//input[@type='checkbox' and @class='form-check-input']"));
		for(WebElement box:checkBoxes) {
			if(!(box.isSelected())) {
				box.click();
			}
		}
		//Drop drop select - specfic country
		WebElement countryElement = driver.findElement(By.xpath("//*[@id='country']"));
		Select countryDropDown=new Select(countryElement);
		countryDropDown.selectByVisibleText("Australia");
		
		//MutliSelect colors in box
		WebElement colorsItemBox = driver.findElement(By.xpath("//*[@id='colors']"));
		Select colorsSelector=new Select(colorsItemBox);
		if(colorsSelector.isMultiple()) {
			colorsSelector.selectByVisibleText("Red");
			colorsSelector.selectByVisibleText("Yellow");
			colorsSelector.selectByVisibleText("Green");
		}
		//select multiple animals
		WebElement animalSelectBox = driver.findElement(By.xpath("//*[@id='animals']"));
		Select animalSelector=new Select(animalSelectBox);
		if(animalSelector.isMultiple()) {
			animalSelector.selectByVisibleText("Elephant");
			animalSelector.selectByVisibleText("Fox");
			animalSelector.selectByVisibleText("Lion");
		}
		//1 way to perform calender and pick a date 
		String year="2025"; String month="May"; String date="24";
		//For Past Date
		//1.select date first
		
//		driver.findElement(By.xpath("//input[@id='datepicker']")).click();
//		while(true) {
//			String calYear = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
//			String calMonth = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
//			if(calMonth.equals(month) && calYear.equals(year)) {
//				break;
//			}
//			driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click();
//		}
//		
//		List<WebElement> alldates = driver.findElements(By.xpath("//div[@id='ui-datepicker-div']//tbody/tr//td/a"));
//		for(WebElement currentDate:alldates) {
//			String expectedDate = currentDate.getText();
//			if(expectedDate.equals(date)) {
//			//	System.out.println(expectedDate);
//				currentDate.click();
//				break;
//			}
//		}
		
		
		//2.Way to perform calender date pick
//		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.findElement(By.xpath("//input[@class='hasDatepicker' and @id='txtDate']")).click();

		// Click the date input to open the calendar
		driver.findElement(By.xpath("//input[@class='hasDatepicker' and @id='txtDate']")).click();

		// Wait and select the year from the dropdown
		WebElement yearDropdown = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@aria-label='Select year']")));
		Select yearSelect = new Select(yearDropdown);
		yearSelect.selectByVisibleText(year); // e.g., "2024"

		// Wait and select the month from the dropdown
		WebElement monthDropdown = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@aria-label='Select month']")));
		Select monthSelect = new Select(monthDropdown);
		monthSelect.selectByVisibleText(month); // e.g., "June"

		
		List<WebElement> dateSelection = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody/tr/td"));
		for(WebElement d:dateSelection) {
			String expectedDate = d.getText();
			if(expectedDate.equals(date)) {
				d.click();
			}
		}
		//Drag and drop
		WebElement src = driver.findElement(By.xpath("//*[@id='draggable']"));
		WebElement destination = driver.findElement(By.xpath("//*[@id='droppable']"));
		Actions action=new Actions(driver);
		action.dragAndDrop(src, destination).perform();
		//driver.close();
		//copy and paste on dblclick
		WebElement firstElement = driver.findElement(By.xpath("//input[@id='field1']"));
		WebElement secondBox = driver.findElement(By.xpath("//input[@id='field2']"));
		WebElement copyButton = driver.findElement(By.xpath("//*[@id=\"HTML10\"]/div/button"));
		firstElement.clear();
		firstElement.sendKeys("Irshad Tamboli");
		action.doubleClick(copyButton).perform();
		String textBox = secondBox.getAttribute("value");
		System.out.println(textBox);
		
		//start or stop
		driver.findElement(By.xpath("//*[@name='start' or name='stop']")).click();
		driver.findElement(By.xpath("//button[@id='alertBtn']")).click();
		driver.switchTo().alert().accept();
		
		driver.findElement(By.xpath("//button[@id='confirmBtn']")).click();
		driver.switchTo().alert().dismiss();
		
		driver.findElement(By.xpath("//button[@id='promptBtn']")).click();
		
		Alert alert = driver.switchTo().alert();
		alert.sendKeys("Irshad");
		alert.accept();
		
		driver.findElement(By.xpath("//button[text()='New Tab']")).click();
		System.out.println(driver.getCurrentUrl());
		Set<String> allWindows = driver.getWindowHandles();
		Iterator<String> allWindow = allWindows.iterator();
		String parentId = allWindow.next();
		driver.switchTo().window(parentId);
		System.out.println("Parent Window");
		System.out.println(parentId+ " "+ driver.getTitle());
		
		String childId = allWindow.next();
		driver.switchTo().window(childId);
		System.out.println("child window switched from parent");
		System.out.println(childId+" "+driver.getTitle());
		
		
		driver.switchTo().window(parentId);
		System.out.println(driver.getTitle());
		
		
		action.keyDown(Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL).perform();
		action.keyDown(Keys.ENTER).keyUp(Keys.ENTER).perform();
	}

}

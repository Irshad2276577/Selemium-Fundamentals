package firstProgram;

import java.io.File;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class FirstDayAssignment {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
//		driver.get("https://www.flipkart.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		
		//static table
//		List<WebElement> allData = driver.findElements(By.xpath("//table[@name='BookTable']//tr"));
//		for(int row=1;row<allData.size();row++) {
//			List<WebElement> clmn = allData.get(row).findElements(By.tagName("td"));
//			for(int cl=0;cl<clmn.size();cl++) {
//				String text = clmn.get(cl).getText();
//				System.out.println(text+ " ");
//			}
//			System.out.println();
//			
//		}
		
		//dynamic table
		List<WebElement> all = driver.findElements(By.xpath("//table[@id='taskTable']//tr"));
		
		for(int r=1;r<all.size();r++) {
			List<WebElement> clmn = all.get(r).findElements(By.tagName("td"));
			for(int c=0;c<clmn.size();c++) {
				System.out.println(clmn.get(c).getText()+" ");
				
			}
			System.out.println();
		}
		
		
		//form
//		driver.findElement(By.id("name")).sendKeys("Irshad Tamboli");
//		driver.findElement(By.id("email")).sendKeys("irshadtamboli@gmail.com");
//		driver.findElement(By.id("phone")).sendKeys("123452545");
//		driver.findElement(By.id("textarea")).sendKeys("Pune");
//		//select gender or radio button
//		driver.findElement(By.id("male")).click();
//		//select multiple wwek days
//		List<WebElement> weekDaysSelection = driver.findElements(By.xpath("//input[@type='checkbox' and @class='form-check-input']"));
//		for(WebElement weekDay:weekDaysSelection) {
//			if(!(weekDay.isSelected())) {
//				weekDay.click();
//			}
//		}
//		//select by country from dropdown
//		WebElement countryDropDown = driver.findElement(By.id("country"));
//		Select cs=new Select(countryDropDown);
//		cs.selectByVisibleText("India");
//		
//		WebElement elements = driver.findElement(By.id("colors"));
//		Select csm=new Select(elements);
//		if(csm.isMultiple()) {
//			csm.selectByVisibleText("Red");
//			csm.selectByVisibleText("Blue");
//			csm.selectByVisibleText("Green");
//		}
//		
//		WebElement animal = driver.findElement(By.id("animals"));
//		Select csa=new Select(animal);
//		if(csa.isMultiple()) {
//			csa.selectByVisibleText("Zebra");
//			csa.selectByVisibleText("Lion");
//			csa.selectByVisibleText("Rabbit");
//		}
//		//date picker
//		String date="4";
//		String month="June";
//		String year="2024";
//		driver.findElement(By.xpath("//input[@class='hasDatepicker' and @id='datepicker']")).click();
//		while(true) {
//			String monthCal = driver.findElement(By.xpath("//div[@class='ui-datepicker-title']//span[@class='ui-datepicker-month']")).getText();
//			String yearCal = driver.findElement(By.xpath("//div[@class='ui-datepicker-title']//span[@class='ui-datepicker-year']")).getText();
//			if(monthCal.equals(month) && yearCal.equals(year)) {
//				break;
//			}	
//			driver.findElement(By.xpath("//a[@data-handler='prev']")).click();
//			List<WebElement> allDate = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']/tbody/tr//td/a"));
//			for(WebElement d:allDate) {
//				String text = d.getText();
//				if(text.equals(date)) {
//					d.click();
//				}
//				
//			}
////		//file upload single
//			String file1="C:\\TempFiles\\test.txt";
//			String file2="C:\\TempFiles\\test2.txt";
//		driver.findElement(By.xpath("//input[@id='singleFileInput']")).sendKeys(file1);
//		driver.findElement(By.xpath("//input[@id='multipleFilesInput']")).sendKeys(file1+"\n"+file2);
//		
//		//toggle button
//		driver.findElement(By.xpath("//button[@name='start' or @name='stop']")).click();
//		
//		//alert
//		driver.findElement(By.id("alertBtn")).click();
//		driver.switchTo().alert().accept();
//		driver.findElement(By.id("confirmBtn")).click();
//		driver.switchTo().alert().dismiss();
//		driver.findElement(By.id("promptBtn")).click();
//		Alert sendBox = driver.switchTo().alert();
//		sendBox.sendKeys("HArry");
//		sendBox.accept();
		
		//new Window switch parent to child
//		driver.findElement(By.xpath("//button[text()='New Tab']")).click();
//		Set<String> mul = driver.getWindowHandles();
//		Iterator<String> iterator = mul.iterator();
//		System.out.println("===PARENT WINDOw===");
//		String parentWindow = iterator.next();
//		System.out.println(driver.getCurrentUrl());
//		driver.switchTo().window(parentWindow);
//		System.out.println("parent window" + driver.getCurrentUrl());
//		String childWindow = iterator.next();
//		driver.switchTo().window(childWindow);
//		System.out.println("child window"+driver.getCurrentUrl());
//		driver.switchTo().window(parentWindow);
		
		
		//drag and drop
//		WebElement src = driver.findElement(By.xpath("//div[@id='draggable']"));
//		WebElement dest = driver.findElement(By.xpath("//div[@id='droppable']"));
//		Actions act=new Actions(driver);
//		act.dragAndDrop(src, dest).perform();
//		
//		WebElement inBox = driver.findElement(By.xpath("//*[@id='field1']"));
//		inBox.clear();
//		inBox.sendKeys("Janu Sharma");
//		WebElement box2 = driver.findElement(By.xpath("//*[@id='field2']"));
//		WebElement but = driver.findElement(By.xpath("//div[@id='HTML10']/div/button"));
//		act.doubleClick(but).perform();
//		
		//search and keyboard action
//		WebElement element = driver.findElement(By.xpath("//div[@class='wikipedia-search-main-container']/form/div//span[@class='wikipedia-input-box']/input"));
//		element.sendKeys("Gellli");
//		act.keyDown(Keys.ENTER).keyUp(Keys.ENTER).perform();
//		
		//Taking screenshot full page
//		TakesScreenshot sc=(TakesScreenshot)driver;
//		File src = sc.getScreenshotAs(OutputType.FILE);
//		File dest=new File("C:\\TempFiles\\screenshot\\1.png");
//		src.renameTo(dest);
//		
//		WebElement sc1 = driver.findElement(By.xpath("//div[@id='HTML12']"));
//		File src1 = sc1.getScreenshotAs(OutputType.FILE);
//		File dest1=new File("C:\\\\TempFiles\\\\screenshot\\\\fupage.png");
//		src1.renameTo(dest1);
		
		//scroll the page
//		WebElement element = driver.findElement(By.xpath("//div[@class='_1ZMrY_']"));
//		JavascriptExecutor js=(JavascriptExecutor)driver;
//		//js.executeScript("arguments[0].scrollIntoView()", element);
//		Thread.sleep(6000);
//		js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
//		System.out.println(js.executeScript("return window.pageYOffset"));	
		//driver.close();
	}
}


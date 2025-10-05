package JavaScriptHAndler;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CaptureScreenshot {
	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		//driver.get("https://testautomationpractice.blogspot.com/");
		driver.get("https://www.google.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		//full page
		TakesScreenshot ts=(TakesScreenshot)driver;
		File file = ts.getScreenshotAs(OutputType.FILE);
		File targetfile=new File("C:\\TempFiles\\screenshot\\googlepage.png");
		file.renameTo(targetfile);
		
//		//2.specific section
//		WebElement dynamicPage = driver.findElement(By.xpath("//div[@id='HTML12']"));
//		File file2=dynamicPage.getScreenshotAs(OutputType.FILE);
//		File targetfile2=new File("C:\\TempFiles\\screenshot\\nextpage.png");
//		file2.renameTo(targetfile2);
		
		driver.quit();
	}

}

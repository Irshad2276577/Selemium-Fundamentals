package JavaScriptHAndler;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;


public class UploadFiles {
	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@id='singleFileInput']")).sendKeys("C:\\TempFiles\\test.txt");
		String file1="C:\\TempFiles\\test.txt";
		String file2="C:\\TempFiles\\test2.txt";
		
		driver.findElement(By.xpath("//input[@id='multipleFilesInput']")).sendKeys(file1+"\n"+file2);
	}

}

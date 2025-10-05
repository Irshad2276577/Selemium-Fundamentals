package BrokenLinks;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class practice{
	public static void main(String[] args) throws IOException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		List<WebElement> links = driver.findElements(By.tagName("a"));
		for(WebElement linkValue:links) {
			String linkval = linkValue.getAttribute("href");
			if(linkval==null || linkval.isEmpty()) {
				System.out.println("no val");
				continue;
			}
			URL linkurl = new URL(linkval);
			HttpURLConnection openConnection =(HttpURLConnection) linkurl.openConnection();
			openConnection.connect();
			
			if(openConnection.getResponseCode()>=400) {
				System.out.println("broken link");
			}else {
				System.out.println("no");
			}
			
		}
	}
}

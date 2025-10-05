package BrokenLinks;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class broken {
	public static void main(String[] args) throws IOException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		List<WebElement> links = driver.findElements(By.tagName("a"));
		System.out.println(links.size());
		
		int okLink=0,brokeLink=0;
		for(WebElement linkElement:links) {
			String linkValue = linkElement.getAttribute("href");
			if(linkValue==null || linkValue.isEmpty()) {
				System.out.println("no value" );
				continue;
			}
			
		URL linkURL = new URL(linkValue);
		HttpURLConnection conn = (HttpURLConnection)linkURL.openConnection();
		conn.connect();
			
		if(conn.getResponseCode()>=400) {
			brokeLink++;
		}else {
			okLink++;
		   }
		}
		System.out.println("Broke link " +brokeLink +" ok Link :" +okLink);
	}
}

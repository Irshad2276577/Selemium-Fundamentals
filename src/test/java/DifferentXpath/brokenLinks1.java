package DifferentXpath;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class brokenLinks1 {
	public static void main(String[] args) throws  IOException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		List<WebElement> element = driver.findElements(By.tagName("a"));
		for(WebElement e:element) {
			String urlValue = e.getAttribute("href");
			if(urlValue==null || urlValue.isEmpty()) {
				continue;
			}
			URL linkURL = new URL(urlValue);
			HttpURLConnection conn = (HttpURLConnection)linkURL.openConnection();
			conn.connect();
			if(conn.getResponseCode()>=400) {
				System.out.println("broken link");
			}else {
				System.out.println("Ok Link.");
			}
		}
	}
}

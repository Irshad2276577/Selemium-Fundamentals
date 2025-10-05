package MouserOver;

import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class OpenTwoWindows {
	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		System.out.println(driver.getCurrentUrl());
		driver.switchTo().newWindow(WindowType.TAB);//selenium 4x feature
		driver.switchTo().newWindow(WindowType.WINDOW);//selenium 4x features
		driver.get("https://www.flipkart.com");
		System.out.println(driver.getCurrentUrl());
	}

}

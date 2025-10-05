package MouserOver;

import java.time.Duration;
import org.openqa.selenium.chrome.ChromeDriver;

public class sliderActions {
	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		//Pending
	}
}

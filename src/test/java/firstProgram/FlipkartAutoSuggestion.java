package firstProgram;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FlipkartAutoSuggestion {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com");
		driver.manage().window().maximize();
		WebElement searchBox = driver.findElement(By.name("q"));
		searchBox.sendKeys("shoes");
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		List<WebElement> suggestions = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//form[contains(@class,'_2rslOn header-form-search')]/ul/li")));
		
		for(WebElement suggest:suggestions) {
			String textIdd = suggest.getText();
			System.out.println(textIdd);
			if(textIdd.equalsIgnoreCase("shoes for women")) {
				Actions act=new Actions(driver);
				act.keyDown(Keys.ENTER).keyUp(Keys.ENTER).perform();
			}
		}
		
	}

}

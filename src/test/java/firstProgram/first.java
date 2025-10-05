package firstProgram;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.*;
import org.openqa.selenium.bidi.module.Input;

public class first {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.google.com");
		driver.manage().window().maximize();
		WebElement searchBox = driver.findElement(By.name("q"));
		searchBox.sendKeys("Java");
		//List<WebElement> elements = driver.findElements(By.xpath("//ul[@role='listbox']/li//div[@role='option']"));	
//		List<WebElement> elements = 
//				driver.findElements
//				(By.xpath(""));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            List<WebElement> suggestions = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                    By.xpath("//ul[@role='listbox']//li//div[contains(@class, 'wM6W7d')]")
                )
          );
            

            System.out.println("Suggestions found: " + suggestions.size());
            
            for (WebElement suggestion : suggestions) {
                String text = suggestion.getText();
                System.out.println(text);
                if (text.equalsIgnoreCase("java")) {
                    suggestion.click();
                    break;
                }
            }
//		System.out.println(elements.size());
	}
}

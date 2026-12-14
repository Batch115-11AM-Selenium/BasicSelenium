package KeyBoardActions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyBoardActionsClass3 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\My Personal\\Batches\\Batch115_11AM\\chromedriver\\chromedriver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		Actions K = new Actions(driver);
		driver.get("https://www.google.com/");
					
		Thread.sleep(500);
		
		driver.findElement(By.id("ti6dpd")).sendKeys("Book IPL Tickets now");
		
		Thread.sleep(1000);
		K.keyDown(Keys.BACK_SPACE).keyUp(Keys.BACK_SPACE).perform();
		Thread.sleep(1000);
		K.keyDown(Keys.BACK_SPACE).keyUp(Keys.BACK_SPACE).perform();
		Thread.sleep(1000);
		K.keyDown(Keys.BACK_SPACE).keyUp(Keys.BACK_SPACE).perform();
		Thread.sleep(1000);
		K.keyDown(Keys.BACK_SPACE).keyUp(Keys.BACK_SPACE).perform();
		Thread.sleep(1000);
		K.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).perform();
		Thread.sleep(1000);
		K.keyDown(Keys.DELETE).keyUp(Keys.DELETE).perform();
		
	
		

		
		

	}

}

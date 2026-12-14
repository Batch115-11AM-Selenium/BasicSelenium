package KeyBoardActions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyBoardActionsClass1 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\My Personal\\Batches\\Batch115_11AM\\chromedriver\\chromedriver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		Actions K = new Actions(driver);
		driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
					
		Thread.sleep(500);
		
		driver.findElement(By.name("txtUserName")).sendKeys("selenium");
		Thread.sleep(2000);
		K.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();
		Thread.sleep(2000);		
		
		driver.findElement(By.name("txtPassword")).sendKeys("cypress");
		
		Thread.sleep(2000);
		K.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();
		Thread.sleep(2000);	
		driver.findElement(By.name("Submit")).click();
		
		Thread.sleep(2000);
		K.keyDown(Keys.ENTER).keyUp(Keys.ENTER).perform();
		

		
		

	}

}

package MouseActionsPacl;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClickClass1 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\My Personal\\Batches\\Batch115_11AM\\chromedriver\\chromedriver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		Actions K = new Actions(driver);
		
		
		driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
		
		WebElement W = driver.findElement(By.linkText("OrangeHRM"));
		
		Thread.sleep(2000);
		
		K.contextClick(W).perform();

	}

}

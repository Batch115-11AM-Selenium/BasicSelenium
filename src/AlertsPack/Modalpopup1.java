package AlertsPack;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Modalpopup1 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\My Personal\\Batches\\Batch115_11AM\\chromedriver\\chromedriver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		
		driver.get("C:\\My Personal\\Batches\\Selenium Elements\\Model Popup.html");
		
		driver.findElement(By.id("Modal")).click();
		
		Thread.sleep(2000);
		
	    driver.switchTo().activeElement();   //navigates to modal popup
		
		
	   driver.findElement(By.className("close")).click();
		
		
		

	}

}

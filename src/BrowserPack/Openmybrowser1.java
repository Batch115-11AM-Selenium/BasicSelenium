package BrowserPack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Openmybrowser1 {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\My Personal\\Batches\\Batch115_11AM\\chromedriver\\chromedriver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		
		driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
		
		WebElement UN = driver.findElement(By.name("txtUserName"));
						UN.sendKeys("selenium");
						
		WebElement PWD = driver.findElement(By.name("txtPassword"));
						PWD.sendKeys("cypress");
						
		WebElement SUB = driver.findElement(By.name("Submit"));
						SUB.click();
		
	
		
		
		
	}

}

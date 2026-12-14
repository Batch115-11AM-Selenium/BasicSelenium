package HandlingDropDown;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingDropdownprintall {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\My Personal\\Batches\\Batch115_11AM\\chromedriver\\chromedriver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		
		driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
		
		driver.findElement(By.name("txtUserName")).sendKeys("selenium");
		driver.findElement(By.name("txtPassword")).sendKeys("cypress");
		driver.findElement(By.name("Submit")).click();
		
		driver.switchTo().frame(driver.findElement(By.id("rightMenu")));  //moved to the frame based on WebElement
		
		WebElement DD = driver.findElement(By.id("loc_code"));  //dropdown webelement
		
		List<WebElement> allddcount = DD.findElements(By.tagName("option"));
		
		System.out.println("The Number of Elements in the dropdown are : " +allddcount.size());
		
		
		for(int y = 0 ; y < allddcount.size() ; y++)
		{
			System.out.println(allddcount.get(y).getText());
		}
		
		
		
		
		
		
		
		
	}

}

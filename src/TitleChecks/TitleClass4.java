package TitleChecks;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TitleClass4 {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\My Personal\\Batches\\Batch115_11AM\\chromedriver\\chromedriver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		
		driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
		
		
		String hometitle = driver.getTitle();
		
		if(hometitle.equals("Orange HRM - New Level of HR Management"))
		{
			System.out.println("Home Page Title validated successfully");
		}
		else
		{
			System.out.println("Incorrect Home page Title");
		}
		
		
		driver.findElement(By.name("txtUserName")).sendKeys("selenium");
		driver.findElement(By.name("txtPassword")).sendKeys("cypress");
		driver.findElement(By.name("Submit")).click();
		
		String aftertitle = driver.getTitle();
		
		
		if(aftertitle.equals("Orange HRM"))
		{
			System.out.println("After Login Page Title validated successfully");
		}
		else
		{
			System.out.println("Incorrect After Login page Title");
		}
		
		
		
	}

}

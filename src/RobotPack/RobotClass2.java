package RobotPack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RobotClass2 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\My Personal\\Batches\\Batch115_11AM\\chromedriver\\chromedriver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		Actions K = new Actions(driver);
		driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
					
		Thread.sleep(500);
		
		driver.findElement(By.name("txtUserName")).sendKeys("selenium");
		driver.findElement(By.name("txtPassword")).sendKeys("cypress");
		driver.findElement(By.name("Submit")).click();
		
		WebElement W = driver.findElement(By.id("pim"));
		
		K.moveToElement(W).perform();
		
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//*[@id=\"pim\"]/ul/li[2]/a/span")).click();
		
		Thread.sleep(1000);
		
		driver.switchTo().frame(driver.findElement(By.id("rightMenu")));
		
		driver.findElement(By.id("txtEmployeeId")).clear();
		Thread.sleep(1000);
		driver.findElement(By.id("txtEmployeeId")).sendKeys("9945");
		driver.findElement(By.name("txtEmpFirstName")).sendKeys("Rose");
		driver.findElement(By.name("txtEmpLastName")).sendKeys("Sunflower");
		driver.findElement(By.name("txtEmpMiddleName")).sendKeys("Marigold");
		driver.findElement(By.name("txtEmpNickName")).sendKeys("Bsicutis");
		Thread.sleep(1000);
		
		K.moveToElement(driver.findElement(By.id("photofile"))).click().perform();
		
		
		
		
		

	}

}

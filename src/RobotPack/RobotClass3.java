package RobotPack;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RobotClass3 {

	public static void main(String[] args) throws InterruptedException, AWTException {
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
		
		Thread.sleep(1000);
		
		//challange1:
		StringSelection SS = new StringSelection("C:\\My Personal\\Batches\\Batch113_9AM_Playwright\\Images\\Interface Cases.jpg");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(SS, null);   //Cntl+C
		
		Thread.sleep(1000);
		//challange2
		Robot R = new Robot();
		
		R.keyPress(KeyEvent.VK_CONTROL);
		R.keyPress(KeyEvent.VK_V);
		R.keyRelease(KeyEvent.VK_CONTROL);
		R.keyRelease(KeyEvent.VK_V);
		
		Thread.sleep(1000);
		//challange3
		R.keyPress(KeyEvent.VK_ENTER);
		R.keyRelease(KeyEvent.VK_ENTER);
		
		
		
		
		
		
		

	}

}

package CloseVsQuit;

import java.util.ArrayList;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class CloseClass1 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\My Personal\\Batches\\Batch115_11AM\\chromedriver\\chromedriver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		
		driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
		
		driver.findElement(By.name("txtUserName")).sendKeys("selenium");
		driver.findElement(By.name("txtPassword")).sendKeys("cypress");
		driver.findElement(By.name("Submit")).click();
		
		System.out.println("Title After Login : " +driver.getTitle());
		
		Actions K = new Actions(driver);
		
		K.moveToElement(driver.findElement(By.id("help"))).perform();
		
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//*[@id=\"help\"]/ul/li[2]/a/span")).click();
		
		Thread.sleep(2000);
		
		Set<String> openwins = driver.getWindowHandles();  //windows are not in order
		
		ArrayList<String> winsorder = new ArrayList(openwins);
		
		driver.switchTo().window(winsorder.get(1));   //driver switches to child window
		
		Thread.sleep(2000);
		
		System.out.println("Title After Proper coding part : " +driver.getTitle());
		
		Thread.sleep(3000);
		
		driver.switchTo().window(winsorder.get(0));   //driver switches to parent window
		
		Thread.sleep(3000);
		
		driver.switchTo().window(winsorder.get(1));   //driver switches to child window
		
		Thread.sleep(3000);
		
		driver.switchTo().window(winsorder.get(0));   //driver switches to parent window
		
		Thread.sleep(3000);
		
		driver.close();   //closes current active window
		
		
		
		
		
		
		
		
	}

}

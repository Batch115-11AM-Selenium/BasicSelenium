package MouseActionsPacl;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragandDropClass1 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\My Personal\\Batches\\Batch115_11AM\\chromedriver\\chromedriver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		Actions K = new Actions(driver);
		
		
		driver.get("C:\\My Personal\\Batches\\Selenium Elements\\Drag and Drop.html");
		
		WebElement S = driver.findElement(By.id("drag1"));
		WebElement T = driver.findElement(By.id("draghere"));
		
		Thread.sleep(2000);
		
		K.dragAndDrop(S , T).perform();

	}

}

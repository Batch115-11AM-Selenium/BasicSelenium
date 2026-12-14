package CheckBoxPack;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class CheckBoxClass3 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\My Personal\\Batches\\Batch115_11AM\\chromedriver\\chromedriver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		
		driver.get("C:\\My Personal\\Batches\\Selenium Elements\\Country Check box.html");
		
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/form/input[1]")).click();
		driver.findElement(By.xpath("/html/body/form/input[2]")).click();
		driver.findElement(By.xpath("/html/body/form/input[3]")).click();
		driver.findElement(By.xpath("/html/body/form/input[4]")).click();
		driver.findElement(By.xpath("/html/body/form/input[5]")).click();
		
		
		
		
		

	}

}

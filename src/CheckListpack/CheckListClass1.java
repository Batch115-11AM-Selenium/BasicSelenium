package CheckListpack;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckListClass1 {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\My Personal\\Batches\\Batch115_11AM\\chromedriver\\chromedriver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		
		driver.get("C:\\My Personal\\Batches\\Selenium Elements\\Country Name.Htm");
		
		WebElement CL = driver.findElement(By.id("CheckList"));
		
		List<WebElement> CLCount = CL.findElements(By.tagName("option"));
		
		System.out.println("The Number of Countries : " +CLCount.size());
		

	}

}

package CheckListpack;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class CheckListClass2 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\My Personal\\Batches\\Batch115_11AM\\chromedriver\\chromedriver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		
		driver.get("C:\\My Personal\\Batches\\Selenium Elements\\Country Name.Htm");
		
		WebElement CL = driver.findElement(By.id("CheckList"));
		
		List<WebElement> CLCount = CL.findElements(By.tagName("option"));
		
		System.out.println("The Number of Countries : " +CLCount.size());
		
		Thread.sleep(1000);
		
		Select E = new Select(CL);
		
		E.selectByIndex(23);
		E.selectByVisibleText(" Argentina");
		E.selectByIndex(78);
		E.selectByVisibleText(" Belgium");
		
		
		
		
		

	}

}

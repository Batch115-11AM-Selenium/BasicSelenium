package AlertsPack;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertsClass2 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\My Personal\\Batches\\Batch115_11AM\\chromedriver\\chromedriver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		
		driver.get("C:\\My Personal\\Batches\\Selenium Elements\\Alert Message.html");
		
		driver.findElement(By.xpath("/html/body/button")).click();
		
		Thread.sleep(2000);
		
		Alert H = driver.switchTo().alert();
		
		System.out.println(H.getText());
		
		H.accept();   //click on OK
		//H.dismiss();  //click on Cancel
		
		
		

	}

}

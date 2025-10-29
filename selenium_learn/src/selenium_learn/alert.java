package selenium_learn;
import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class alert {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		
		//implicit wait 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("file:///home/dell/selenium_textbox_testing/alertbox.html");
		Thread.sleep(2000);
		driver.manage().window().maximize();
		
		
		//clicking okay in alert box
		
		WebElement button1 = driver.findElement(By.xpath("/html/body/button[1]"));
		button1.click();
		
		Alert alert = driver.switchTo().alert();
		alert.accept();
		
		//clicking close 
		
		WebElement button2 = driver.findElement(By.xpath("/html/body/button[2]"));
		button2.click();
		
		Alert alert2 = driver.switchTo().alert();
		
		alert2.dismiss();
		
		alert2.accept();
		
		//wrting in the field of alert 
		WebElement button3 = driver.findElement(By.xpath("/html/body/button[3]"));
		button3.click();
		
		Alert alert3 = driver.switchTo().alert();
		alert3.sendKeys("I love testing");
	
		alert3.accept();
	
		alert3.accept();
		
	}


}

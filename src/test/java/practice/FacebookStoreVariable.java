package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookStoreVariable {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		String email="rcempire@gmail.com";
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		WebElement emailTextfield=driver.findElement(By.xpath("//input[@id='email']"));
		emailTextfield.sendKeys(email);
		driver.navigate().refresh();
		Thread.sleep(1000);
		emailTextfield.sendKeys(email);
	}

}

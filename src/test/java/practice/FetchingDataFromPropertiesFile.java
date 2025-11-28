package practice;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import genericUtility.PropertiesUtility;

public class FetchingDataFromPropertiesFile {

	public static void main(String[] args) throws IOException, InterruptedException {
		PropertiesUtility pUtil = new PropertiesUtility();
		String URL = pUtil.getDataFromProperties("url");
		String UN = pUtil.getDataFromProperties("un");
		String PS = pUtil.getDataFromProperties("psw");
		System.out.println(URL);
		System.out.println(UN);
		System.out.println(PS);
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.instagram.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys(UN);
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys(PS);
		driver.findElement(By.xpath("//button[contains(@class,'xjbqb8w x1i5p2am ')]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[text()='Log in']")).click();
		
	}

}

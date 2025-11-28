package practice;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import ObjectRepo.LoginPage;
import genericUtility.PropertiesUtility;

public class VTigerLoginPage {

	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		PropertiesUtility pUtility = new PropertiesUtility();
		String url =pUtility.getDataFromProperties("url");
		String UN =pUtility.getDataFromProperties("username");
		String PWD =pUtility.getDataFromProperties("password");
		LoginPage l = new LoginPage(driver);
		driver.get(url);
		l.loginToApplication(UN, PWD);
	}

}

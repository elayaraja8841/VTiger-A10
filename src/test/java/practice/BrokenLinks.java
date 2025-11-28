package practice;

import java.io.IOException;
import java.net.URL;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import genericUtility.SeleniumUtility;
import java.net.HttpURLConnection;

public class BrokenLinks {

	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		SeleniumUtility su = new SeleniumUtility();
		su.maximizeWindow(driver);
		su.implicitWait(driver, 15);
		driver.get("https://www.facebook.com/");
		List<WebElement> allLinks= driver.findElements(By.xpath("//a"));
//		for(WebElement link:allLinks)
//		{
//			String url =link.getAttribute("href");
//			if(!url.isEmpty() && !url.equals(null))
//			{
//				URL u = new URL(url);
//				HttpURLConnection h=(HttpURLConnection)u.openConnection();
//				h.connect();
//				if(h.getResponseCode()>=400)
//				{
//					System.out.println("The link is broken"+ link.getText());
//				}
//			}
//		}
		
		for(WebElement link :allLinks)
		{
		
			String a = link.getAttribute("href");
			if(!a.isEmpty() && !a.equals(null))
			{
				URL url = new URL(a);
				HttpURLConnection h=(HttpURLConnection)url.openConnection();
				h.connect();
				if(h.getResponseCode()>=400)
				{
					System.out.println(link.getText());
				}
			}
				
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}

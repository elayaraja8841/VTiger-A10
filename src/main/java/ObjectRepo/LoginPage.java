package ObjectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	//Locating the webelement
	
	@FindBy(xpath ="//input[@name='user_name']")
	private WebElement usernameTextField;
	
	@FindBy(xpath="//input[@name='user_password']")
	private WebElement passwordTextField;
	
	@FindBy(xpath="//input[@id='submitButton']")
	private WebElement loginBtn;
	
	//Initializing the WebElement
	
	public LoginPage(WebDriver driver){
		PageFactory.initElements(driver, this);
	}

	//public getter method
	public WebElement getUsernameTextField() {
		return usernameTextField;
	}

	public WebElement getPasswordTextField() {
		return passwordTextField;
	}

	public WebElement getLoginBtn() {
		return loginBtn;
	}
	
	//Utilizing the WebElement
	public void loginToApplication(String UN,String PWD)
	{
		getUsernameTextField().sendKeys(UN);
		getPasswordTextField().sendKeys(PWD);
		getLoginBtn().click();
	}

	
}

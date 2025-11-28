package ObjectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.SeleniumUtility;

/**
 * This is a Home Page POM class
 * @author Madara
 * @version 25-11-05
 */
public class HomePage {
	@FindBy(xpath ="//a[@href='index.php?module=Leads&action=index']")
	private WebElement leadsMenu;
	
	@FindBy(xpath="//a[@href='index.php?module=Accounts&action=index']")
	private WebElement organizationsMenu;
	
	@FindBy(xpath="//img[@src='themes/softed/images/user.PNG']")
	private WebElement accountsIcon;
	
	@FindBy(xpath="//a[@href='index.php?module=Users&action=Logout']")
	private WebElement signOutOption;
	
	public HomePage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}

	public WebElement getLeadsMenu() {
		return leadsMenu;
	}

	public WebElement getOrganizationsMenu() {
		return organizationsMenu;
	}

	public WebElement getAccountsIcon() {
		return accountsIcon;
	}

	public WebElement getSignOutOption() {
		return signOutOption;
	}
	
	/**
	 * This is a business library to click on leads menu
	 */
	public void clickOnLeadsMenu() {
		getLeadsMenu().click();
	}
	
	/**
	 * This is a business library to click on Organizations menu
	 */
	public void clickOnOrganizations() {
		getOrganizationsMenu().click();
	}
	
	/**
	 * This is a business library to perform sign out operation
	 * @param driver
	 */
	public void clickOnSignOutMenu(WebDriver driver) {
		SeleniumUtility sUtility = new SeleniumUtility();
		sUtility.mouseHovering(driver,getAccountsIcon());
		getSignOutOption().click();
	}
}

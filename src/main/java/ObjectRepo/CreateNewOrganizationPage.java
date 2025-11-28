package ObjectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.SeleniumUtility;

/**
 * This is a Creating New Organization page POM class
 * @param orgName
 * @param website
 * @param industry
 * @param phone
 */
public class CreateNewOrganizationPage {
	@FindBy(xpath="//input[@name='accountname']")
	private WebElement organizationTextField;
	
	@FindBy(xpath="//input[@name='website']")
	private WebElement websiteTextField;
	
	@FindBy(xpath="//input[@name='employees']")
	private WebElement employeeTextField;
	
	@FindBy(xpath="//select[@name='industry']")
	private WebElement industryDropdown;
	
	@FindBy(xpath="//input[@name='phone']")
	private WebElement phoneTextField;
	
	@FindBy(xpath="//input[@name='email1']")
	private WebElement emailTextField;
	
	@FindBy(xpath="//input[@name='ship_city']")
	private WebElement shoppingCityTextField;
	
	@FindBy(xpath="//input[@name='ship_state']")
	private WebElement shoppingSateTextField;
	
	@FindBy(xpath="//input[@name='ship_country']")
	private WebElement shoppingCountryTextField;
	
	@FindBy(xpath="//input[@value='  Save  ']")
	private WebElement saveButton;
	
	public CreateNewOrganizationPage(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}

	public WebElement getOrganizationTextField() {
		return organizationTextField;
	}

	public WebElement getWebsiteTextField() {
		return websiteTextField;
	}

	public WebElement getEmployeeTextField() {
		return employeeTextField;
	}

	public WebElement getIndustrydropdown() {
		return industryDropdown;
	}

	public WebElement getPhoneTextField() {
		return phoneTextField;
	}

	public WebElement getEmailTextField() {
		return emailTextField;
	}

	public WebElement getShoppingCityTextField() {
		return shoppingCityTextField;
	}

	public WebElement getShoppingSateTextField() {
		return shoppingSateTextField;
	}

	public WebElement getShoppingCountryTextField() {
		return shoppingCountryTextField;
	}

	public WebElement getSaveButton() {
		return saveButton;
	}
	
	/**
	 * This is a business library to create new organization
	 * @param orgName
	 * @param website
	 * @param employee
	 */
	public void createNewOrganization(String orgName,String website,String employee )
	{
		getOrganizationTextField().sendKeys(orgName);
		getWebsiteTextField().sendKeys(website);
		getEmployeeTextField().sendKeys(employee);
		getSaveButton().click();
	}
	
	/**
	 * This is a business library to create new organization
	 * @param orgName
	 * @param website
	 * @param industry
	 * @param phone
	 */
	public void createNewOrganization(String orgName,String website,String industry,String phone)
	{
		getOrganizationTextField().sendKeys(orgName);
		getWebsiteTextField().sendKeys(website);
		new SeleniumUtility().selectoptionByValue(getIndustrydropdown(), industry);
		getPhoneTextField().sendKeys(phone);
		getSaveButton().click();
	}
	
	/**
	 * This is a business library to create new organization
	 * @param orgName
	 * @param website
	 * @param phone
	 * @param email
	 * @param shoppingCity
	 * @param ShoppingState
	 * @param ShoppingCountry
	 */
	public void createNewOrganization(String orgName,String website,String phone,String email,String shoppingCity,String ShoppingState,String ShoppingCountry)
	{
		getOrganizationTextField().sendKeys(orgName);
		getWebsiteTextField().sendKeys(website);
		getPhoneTextField().sendKeys(phone);
		getEmailTextField().sendKeys(email);
		getShoppingCityTextField().sendKeys(shoppingCity);
		getShoppingSateTextField().sendKeys(ShoppingState);
		getShoppingCountryTextField().sendKeys(ShoppingCountry);
		getSaveButton().click();
	}
	
}

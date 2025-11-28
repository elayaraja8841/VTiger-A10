package ObjectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.SeleniumUtility;

public class CreatingNewLeadPage {
	@FindBy (xpath="//input[@name='firstname']")
	private WebElement firstNameTextField;
	
	@FindBy (xpath="//input[@name='lastname']")
	private WebElement lastNameTextField;
	
	@FindBy (xpath="//input[@name='company']")
	private WebElement companyTextField;
	
	@FindBy (xpath="//input[@id='designation']")
	private WebElement titleTextField;
	
	@FindBy (xpath="//select[@name='leadsource']")
	private WebElement leadSourceDropdown;
	
	@FindBy (xpath="//input[@id='mobile']")
	private WebElement mobileTextField;
	
	@FindBy (xpath="//input[@id='noofemployees']")
	private WebElement NoOfEmployeestextField;
	
	@FindBy (xpath="//input[@id='city']")
	private WebElement cityTextField;
	
	@FindBy (xpath="//input[@id='state']")
	private WebElement stateTextField;
	
	@FindBy (xpath="//input[@id='country']']")
	private WebElement countryTextField;
	@FindBy (xpath="//input[@value='  Save  ']")
	private WebElement saveButton;
	
	public CreatingNewLeadPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getFirstNameTextField() {
		return firstNameTextField;
	}

	public WebElement getLastNameTextField() {
		return lastNameTextField;
	}

	public WebElement getCompanyTextField() {
		return companyTextField;
	}

	public WebElement getTitleTextField() {
		return titleTextField;
	}

	public WebElement getLeadSourceDropdown() {
		return leadSourceDropdown;
	}

	public WebElement getMobileTextField() {
		return mobileTextField;
	}

	public WebElement getNoOfEmployeestextField() {
		return NoOfEmployeestextField;
	}

	public WebElement getCityTextField() {
		return cityTextField;
	}

	public WebElement getStateTextField() {
		return stateTextField;
	}

	public WebElement getCountryTextField() {
		return countryTextField;
	}

	public WebElement getSaveButton() {
		return saveButton;
	}
	
	/**
	 * This is a business library to create new lead
	 * @param firstName
	 * @param lastName
	 * @param companyName
	 */
	public void createNewLead(String firstName,String lastName,String companyName) {
		getFirstNameTextField().sendKeys(firstName);
		getLastNameTextField().sendKeys(lastName);
		getCompanyTextField().sendKeys(companyName);
		getSaveButton().click();
	}
	
	/**
	 * This is a business library to create new lead
	 * @param lastName
	 * @param companyName
	 * @param title
	 * @param leadSource
	 * @param mobile
	 */
	public void createNewLead(String lastName,String companyName,String title,String leadSource,String mobile) {
		getLastNameTextField().sendKeys(lastName);
		getCompanyTextField().sendKeys(companyName);
		getTitleTextField().sendKeys(title);
		SeleniumUtility sUtility = new SeleniumUtility();
		sUtility.selectoptionByValue(getLeadSourceDropdown(), leadSource);
		getMobileTextField().sendKeys(mobile);
		getSaveButton().click();
	}
	
	/**
	 * This is a business library to create new lead
	 * @param lastName
	 * @param companyName
	 * @param title
	 * @param noOfEmployees
	 * @param mobile
	 * @param cityName
	 * @param stateName
	 * @param countryName
	 */
	public void createNewLead(String lastName,String companyName,String title,String noOfEmployees,String mobile,String cityName,String stateName,String countryName) 
	{
		getLastNameTextField().sendKeys(lastName);
		getCompanyTextField().sendKeys(companyName);
		getTitleTextField().sendKeys(title);
		getNoOfEmployeestextField().sendKeys(noOfEmployees);
		getMobileTextField().sendKeys(mobile);
		getCityTextField().sendKeys(cityName);
		getCityTextField().sendKeys(stateName);
		getCityTextField().sendKeys(countryName);	
		getSaveButton().click();
	}

}

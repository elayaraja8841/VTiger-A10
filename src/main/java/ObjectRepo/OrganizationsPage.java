package ObjectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * This is a orhanizations page POM class
 */
public class OrganizationsPage {
 @FindBy(xpath="//img[@src='themes/softed/images/btnL3Add.gif']")
 private WebElement createNewOrganizationIcon;

 public OrganizationsPage(WebDriver driver)
	{
	PageFactory.initElements(driver, this);	
	}


 public WebElement getCreateNewOrganizationIcon() 
 	{
	return createNewOrganizationIcon;
 	}	

 /**
  * THis a business library to click on create new Oraganization icon
  */
 public void clickOnCreateNewOrganizationicon() 
	{
		getCreateNewOrganizationIcon().click();
	}

}
package TestCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import ObjectRepo.CreateNewOrganizationPage;
import ObjectRepo.HomePage;
import ObjectRepo.OrganizationsPage;
import genericUtility.BaseClass;

public class TC_005 extends BaseClass {
	@Test(groups = {"Regression"})
	public void LE_005() throws EncryptedDocumentException, IOException
	{
		HomePage hp =new HomePage(driver);
		hp.clickOnOrganizations();
		OrganizationsPage op = new OrganizationsPage(driver);
		op.clickOnCreateNewOrganizationicon();
		String orgName =eUtil.getSingleCellDataFromExcel("Organizations", 4, 1);
		String website =eUtil.getSingleCellDataFromExcel("Organizations", 4, 2);
		String industry =eUtil.getSingleCellDataFromExcel("Organizations", 4, 3);
		String phone =eUtil.getSingleCellDataFromExcel("Organizations", 4, 4);
		int randomNumber =jUtil.generateRandomNumber(1000);
		CreateNewOrganizationPage cnop = new CreateNewOrganizationPage(driver);
		cnop.createNewOrganization(orgName+randomNumber, website, industry, phone);
		
		
	}
}

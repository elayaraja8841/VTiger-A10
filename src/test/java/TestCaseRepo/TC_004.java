package TestCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import ObjectRepo.CreateNewOrganizationPage;
import ObjectRepo.HomePage;
import ObjectRepo.LeadsPage;
import ObjectRepo.OrganizationsPage;
import genericUtility.BaseClass;
import genericUtility.SeleniumUtility;

public class TC_004 extends BaseClass {
	@Test(groups = {"Regerssion","Sanity"})
	public void LE_004() throws EncryptedDocumentException, IOException
	{
		HomePage hp =new HomePage(driver);
		hp.clickOnOrganizations();
		OrganizationsPage op = new OrganizationsPage(driver);
		op.clickOnCreateNewOrganizationicon();
		String orgName =eUtil.getSingleCellDataFromExcel("Organizations", 1, 1);
		String website =eUtil.getSingleCellDataFromExcel("Organizations", 1, 2);
		String employees =eUtil.getSingleCellDataFromExcel("Organizations", 1, 3);
		int randomNumber =jUtil.generateRandomNumber(1000);
		CreateNewOrganizationPage cnop = new CreateNewOrganizationPage(driver);
		cnop.createNewOrganization(orgName+randomNumber, website, employees);
	}
}

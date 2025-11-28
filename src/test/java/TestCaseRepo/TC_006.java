package TestCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import ObjectRepo.CreateNewOrganizationPage;
import ObjectRepo.HomePage;
import ObjectRepo.OrganizationsPage;
import genericUtility.BaseClass;

public class TC_006 extends BaseClass {
	@Test(groups = {"Smoke"})
	public void LE_006() throws EncryptedDocumentException, IOException
	{
		HomePage hp =new HomePage(driver);
		hp.clickOnOrganizations();
		OrganizationsPage op = new OrganizationsPage(driver);
		op.clickOnCreateNewOrganizationicon();
		String orgName =eUtil.getSingleCellDataFromExcel("Organizations", 7, 1);
		String website =eUtil.getSingleCellDataFromExcel("Organizations", 7, 2);
		String phone =eUtil.getSingleCellDataFromExcel("Organizations", 7, 3);
		String email =eUtil.getSingleCellDataFromExcel("Organizations", 7, 4);
		String shoppingCity =eUtil.getSingleCellDataFromExcel("Organizations", 7, 5);
		String shoppingState =eUtil.getSingleCellDataFromExcel("Organizations", 7, 6);
		String shoppingCountry =eUtil.getSingleCellDataFromExcel("Organizations", 7, 7);
		int randomNumber =jUtil.generateRandomNumber(1000);
		CreateNewOrganizationPage cnop = new CreateNewOrganizationPage(driver);
		cnop.createNewOrganization(orgName+randomNumber, website, phone, email, shoppingCity, shoppingState, shoppingCountry);
		
	}
}

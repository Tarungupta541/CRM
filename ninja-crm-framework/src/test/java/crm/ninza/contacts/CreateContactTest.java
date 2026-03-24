package crm.ninza.contacts;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import base_Utility.BaseClass;
import generic_utility.FileUtility;
import generic_utility.WebDriverUtility;
import object_repository.Homepage;
import object_repository.SelectCampaignPage;
import object_repository.Contacts.CreateContactPage;

public class CreateContactTest extends BaseClass {

	@Test
	public void ContactTest() throws EncryptedDocumentException, IOException, InterruptedException {

		FileUtility fUtil = new FileUtility();
		String contactname = fUtil.getDataFromExcelFile("contact", 2, 0);

		Homepage hp = new Homepage(driver);
		hp.getContactLink().click();

		CreateContactPage cp = new CreateContactPage(driver);
		cp.getContactpage().click();
		
		cp.getContactName().click();
		WebElement cnctname = cp.getContactName();
		cnctname.sendKeys(contactname);
		
		cp.getOrgName().sendKeys("Qspider");
		cp.getTitleName().sendKeys("Skills up");
		cp.getMobile().sendKeys("7894561230");
		cp.getCampPlus().click();
		
		WebDriverUtility wu = new WebDriverUtility(driver);
		wu.switchToWindowByTitle("Select a Campaign");
		SelectCampaignPage scp= new SelectCampaignPage(driver);
		scp.getSearch().sendKeys("CAM00001");
		scp.getSelectbtn().click();
		wu.switchToWindowByTitle("Create Contact");
		cp.getCreateContact().click();

		
		wu.handleToastMessage(driver, "Successfully");
		
		//String expcntname = driver.findElement(By.xpath("//table[@class='table table-striped table-hover']")).getText();
		//String actualname = contactname;
		//Assert.assertEquals(actualname, expcntname);

	}

}

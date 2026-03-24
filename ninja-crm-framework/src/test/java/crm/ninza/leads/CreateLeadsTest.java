package crm.ninza.leads;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import base_Utility.BaseClass;
import generic_utility.FileUtility;
import generic_utility.WebDriverUtility;
import object_repository.Homepage;
import object_repository.SelectCampaignPage;
import object_repository.Leads.CreateLeadPage;

public class CreateLeadsTest extends BaseClass{

	@Test
	public void LeadsTest() throws InterruptedException, EncryptedDocumentException, IOException {
		
		FileUtility fUtil = new FileUtility();
		String leadname = fUtil.getDataFromExcelFile("lead", 4, 0);
		
		Homepage hp = new Homepage(driver);
		hp.getLeadLink().click();
		
		CreateLeadPage cp = new CreateLeadPage(driver);
		cp.getLeadpage().click();
		cp.getLeadName().click();
		WebElement ledname = cp.getLeadName();
		ledname.sendKeys(leadname);

		
		cp.getCompanyName().sendKeys("jspiders");
		cp.getLeadSource().sendKeys("Amit");
		cp.getIndustry().sendKeys("testyantra");
		cp.getPhone().sendKeys("4596857423");
		cp.getLeadStatus().sendKeys("Active");
		cp.getCmpPlus().click();
		
		Thread.sleep(4000);
		
		WebDriverUtility wu = new WebDriverUtility(driver);
		
		
		SelectCampaignPage scp = new SelectCampaignPage(driver);
		Thread.sleep(3000);
		//WebElement dropdd=  scp.getSelectDD();
		//wu.select(dropdd, "CAM00001");
		//scp.getSearch().sendKeys("CAM00001");
		Thread.sleep(4000);
		scp.getSelectbtn().click();
		Thread.sleep(3000);
		
	//after saving message
		wu.handleToastMessage(driver, "Successfully");
		
		
		
		
	}
}

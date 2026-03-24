package crm.ninza.campaign;

import static org.testng.Assert.assertEquals;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import base_Utility.BaseClass;
import generic_utility.FileUtility;
import generic_utility.WebDriverUtility;
import object_repository.Homepage;
import object_repository.campaign.CreateCampaignPage;
import object_repository.campaign.VerificationPage;

public class CreateCampaignTest extends BaseClass {

	@Test
	public void CampaignTest() throws EncryptedDocumentException, IOException {
		FileUtility fUtil = new FileUtility();
		String campName = fUtil.getDataFromExcelFile("camp", 4, 0);

		Homepage hp = new Homepage(driver);

		CreateCampaignPage cp = new CreateCampaignPage(driver);
		cp.getCamppage().click();
		WebElement cpname = cp.getCampName();
		cpname.sendKeys(campName);

		cp.getTargetsize().sendKeys("10");

		cp.getCreateCamp().click();

		
		// handle popup
		WebDriverUtility wu = new WebDriverUtility(driver);
		wu.handleToastMessage(driver, "Successfully");
		
		/*VerificationPage vp= new VerificationPage(driver);
		String actcampname = vp.getVerification().getText();
		assert.assertEquals(campName,actcampname);	*/
	}

}

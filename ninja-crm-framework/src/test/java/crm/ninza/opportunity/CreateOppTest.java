package crm.ninza.opportunity;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import base_Utility.BaseClass;
import generic_utility.FileUtility;
import generic_utility.WebDriverUtility;
import object_repository.Homepage;
import object_repository.Opportunities.CreateOppPage;

public class CreateOppTest extends BaseClass{

	@Test
	public void OppTest() throws EncryptedDocumentException, IOException {
		FileUtility fUtil = new FileUtility();
		String oppName = fUtil.getDataFromExcelFile("opp", 5, 0);
		
		
		Homepage hp = new Homepage(driver);
		hp.getOpportunityLink().click();
		
		
		CreateOppPage cop = new CreateOppPage(driver);
		
		cop.getOppPage().click();
		
		cop.getOppName().click();
		WebElement opname = cop.getOppName();
		opname.sendKeys(oppName);
		cop.getAmount().sendKeys("5000");
		cop.getBusinessType().sendKeys("Software related");
		cop.getNextStep().sendKeys("develop AI");
		cop.getSalesStage().sendKeys("Initial");
		cop.getLeadPlus().click();
		
		
		
		WebDriverUtility wu = new WebDriverUtility(driver);
		wu.handleToastMessage(driver, "Successfully");

		
	}
}

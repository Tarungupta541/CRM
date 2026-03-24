package object_repository.campaign;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateCampaignPage {

	public CreateCampaignPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//span[text()='Create Campaign']")
	private WebElement campPage;

	public WebElement getCamppage() {
		return campPage;
	}
	// writer camp name
	@FindBy(name = "campaignName")
	private WebElement campname;

	public WebElement getCampName() {
		return campname;
	}

	// for phone number text field
	@FindBy(name = "targetSize")
	private WebElement targetsize;

	public WebElement getTargetsize() {
		return targetsize;
	}

	@FindBy(css = "button[type='submit']")
	private WebElement create;
	
	public WebElement getCreateCamp() {
		return create;
	}


}

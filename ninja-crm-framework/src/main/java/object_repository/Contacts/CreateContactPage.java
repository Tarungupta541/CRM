package object_repository.Contacts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateContactPage {

	public CreateContactPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//span[text()='Create Contact']")
	private WebElement contactPage;

	public WebElement getContactpage() {
		return contactPage;
	}
	// writer camp name
	@FindBy(name = "organizationName")
	private WebElement orgname;

	public WebElement getOrgName() {
		return orgname;
	}

	@FindBy(name = "title")
	private WebElement titlename;

	public WebElement getTitleName() {
		return titlename;
	}
	
	@FindBy(name = "contactName")
	private WebElement contactname;

	public WebElement getContactName() {
		return contactname;
	}
	
	@FindBy(name = "mobile")
	private WebElement mobile;

	public WebElement getMobile() {
		return mobile;
	}
	
	@FindBy(xpath = "//button[contains(@style,'background-color: green')]")
	private WebElement campplus;
	
	public WebElement getCampPlus() {
		return campplus;
	}

	
	@FindBy(css = "button[type='submit']")
	private WebElement createcntct;
	
	public WebElement getCreateContact() {
		return createcntct;
	}


}

package object_repository.Opportunities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateOppPage {

	public CreateOppPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//span[text()='Create Opportunity']")
	private WebElement opppage;

	public WebElement getOppPage() {
		return opppage;
	}

	@FindBy(name = "opportunityName")
	private WebElement oppName;

	public WebElement getOppName() {
		return oppName;
	}

	@FindBy(name = "amount")
	private WebElement amount;

	public WebElement getAmount() {
		return amount;
	}

	@FindBy(name = "businessType")
	private WebElement businesstype;

	public WebElement getBusinessType() {
		return businesstype;
	}

	@FindBy(name = "nextStep")
	private WebElement nxtstp;

	public WebElement getNextStep() {
		return nxtstp;
	}

	@FindBy(name = "salesStage")
	private WebElement sstage;

	public WebElement getSalesStage() {
		return sstage;
	}

	@FindBy(xpath = "//button[contains(@style,'background-color: green')]")
	private WebElement leadplus;

	public WebElement getLeadPlus() {
		return leadplus;
	}

}

package object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage{

	public Homepage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//div[@class='user-icon']")
	private WebElement profile;

	public WebElement getProfile() {
		return profile;
	}

	@FindBy(xpath = "//div[@class='dropdown-item logout']")
	private WebElement logout;

	public WebElement getLogOutLink() {
		return logout;
	}

	@FindBy(xpath = "//a[text()='Contacts']")
	private WebElement contactlink;
	
	public WebElement getContactLink() {
		return contactlink;
	}
	
	@FindBy(xpath = "//a[text()='Leads']")
	private WebElement leadlink;
	
	public WebElement getLeadLink() {
		return leadlink;
	}
	
	@FindBy(xpath = "//a[text()='Opportunities']")
	private WebElement opportunitylink;
	
	public WebElement getOpportunityLink() {
		return opportunitylink;
	}
	
	@FindBy(xpath = "//a[text()='Products']")
	private WebElement productlink;
	
	public WebElement getProducttLink() {
		return productlink;
	}
	
	@FindBy(xpath = "//a[text()='Quotes']")
	private WebElement quoteslink;
	
	public WebElement getQuotesLink() {
		return quoteslink;
	}
	
	@FindBy(xpath = "//a[text()='Purchase Order']")
	private WebElement purchaselink;
	
	public WebElement getPruchaseOrderLink() {
		return purchaselink;
	}
	
	@FindBy(xpath = "//a[text()='Sales Order']")
	private WebElement saleslink;
	
	public WebElement getSalesOrderLink() {
		return saleslink;
	}
	
	@FindBy(xpath = "//a[text()='Invoice']")
	private WebElement invoicelink;
	
	public WebElement getInvoiceLink() {
		return invoicelink;
	}
}
package object_repository.Quotes;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateQuotesPage {

	public CreateQuotesPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//span[text()='Create Quote']")
	private WebElement Quotepage;

	public WebElement getOpenquote() {
		return Quotepage;
	}

	@FindBy(name = "subject")
	private WebElement sub;

	public WebElement getSubject() {
		return sub;
	}

	@FindBy(name = "validTill")
	private WebElement valid;

	public WebElement getValidTill() {
		return valid;
	}

	@FindBy(name = "quoteStage")
	private WebElement qsstage;

	public WebElement getQuoteStage() {
		return qsstage;
	}
	
	@FindBy(xpath = "//button[contains(@style,'background-color: green')]")
	private WebElement oppplus;
	
	public WebElement getOppPlus() {
		return oppplus;
	}

	@FindBy(xpath = "//button[contains(@style,'background-color: green')]")
	private WebElement cntctplus;
	
	public WebElement getCntctPlus() {
		return cntctplus;
	}
	
	@FindBy(name = "address")
	private WebElement adress;

	public WebElement getAddress() {
		return adress;
	}
	
	@FindBy(name = "poBox")
	private WebElement pobox;

	public WebElement getPobox() {
		return pobox;
	}
	
	@FindBy(name = "city")
	private WebElement city;

	public WebElement getCity() {
		return city;
	}
	
	@FindBy(name = "state")
	private WebElement state;

	public WebElement getstate() {
		return state;
	}
	
	@FindBy(name = "postalCode")
	private WebElement pscode;

	public WebElement getPostalCode() {
		return pscode;
	}
	
	@FindBy(name = "country")
	private WebElement country;

	public WebElement getCountry() {
		return country;
	}
	
	@FindBy(xpath = "//button[contains(@style,'background-color: green')]")
	private WebElement addprdct;
	
	public WebElement getProductPlus() {
		return addprdct;
	}
	
	@FindBy(css = "button[type='submit']")
	private WebElement createcntct;
	
	public WebElement getCreateContact() {
		return createcntct;
	}

}

package object_repository.campaign;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class VerificationPage {

	public VerificationPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//td[text()='Together we care']")
	private WebElement verify;
	
	public WebElement getVerification() {
		return verify;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}

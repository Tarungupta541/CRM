package object_repository.Leads;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateLeadPage {

	public CreateLeadPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//span[text()='Create Lead']")
	private WebElement leadpage;

	public WebElement getLeadpage() {
		return leadpage;
	}
	
	@FindBy(name = "name")
	private WebElement leadName;

	public WebElement getLeadName() {
		return leadName;
	}
	
	@FindBy(name = "company")
	private WebElement compName;

	public WebElement getCompanyName() {
		return compName;
	}
	
	@FindBy(name = "leadSource")
	private WebElement leadsource;

	public WebElement getLeadSource() {
		return leadsource;
	}
	
	@FindBy(name = "industry")
	private WebElement indstry;

	public WebElement getIndustry() {
		return indstry;
	}
	
	@FindBy(name = "phone")
	private WebElement phone;

	public WebElement getPhone() {
		return phone;
	}
	
	@FindBy(name = "leadStatus")
	private WebElement ldstatus;

	public WebElement getLeadStatus() {
		return ldstatus;
	}
	
	@FindBy(css = "svg[class='svg-inline--fa fa-plus ']")
	private WebElement cpplus;

	public WebElement getCmpPlus() {
		return cpplus;
	}
	
	
	
	
	
	
	
	
	
	
	
	
}

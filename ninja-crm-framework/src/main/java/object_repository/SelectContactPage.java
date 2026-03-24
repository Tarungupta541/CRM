package object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SelectContactPage {

	public SelectContactPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//input[@placeholder='Search']")
	private WebElement search;

	public WebElement getSearch() {
		return search;
	}
	
	@FindBy(xpath = "//button[@class='select-btn']")
	private WebElement selectbtn;

	public WebElement getSelectbtn() {
		return selectbtn;
	}
}

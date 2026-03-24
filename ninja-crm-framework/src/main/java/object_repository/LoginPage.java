package object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(name = "username")
	private WebElement un;

	public WebElement getUn() {
		return un;
	}

	@FindBy(name = "password")
	private WebElement pwd;

	public WebElement getPwd() {
		return pwd;
	}

	@FindBy(css = "button[type='submit']")
	private WebElement loginBtn;

	public WebElement getLoginBtn() {
		return loginBtn;
	}

	public void login(String username, String password) {
		WebElement un = getUn();
		WebElement pwd = getPwd();
		WebElement loginBtn = getLoginBtn();

		un.sendKeys(username);
		pwd.sendKeys(password);
		loginBtn.click();
	}
}
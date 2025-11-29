package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	private WebDriver driver;


	@FindBy(id = "input-email")
	private WebElement txtEmail;


	@FindBy(id = "input-password")
	private WebElement txtPassword;


	@FindBy(xpath = "//input[@value='Login']")
	private WebElement btnLogin;


	public LoginPage(WebDriver driver) {
	this.driver = driver;
	PageFactory.initElements(driver, this);
	}


	
	public void enterEmail(String email) {
	txtEmail.clear();
	txtEmail.sendKeys(email);
	}


	public void enterPassword(String pwd) {
	txtPassword.clear();
	txtPassword.sendKeys(pwd);
	}


	public void clickLogin() {
	btnLogin.click();
	}

}

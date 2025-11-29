package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

	private WebDriver driver;


	@FindBy(xpath = "//span[text()='My Account']")
	private WebElement myAccount;


	@FindBy(linkText = "Login")
	private WebElement loginLink;

	@FindBy(xpath="//a[text()=\"Register\"]")
	private WebElement RegisterLink;

	//a[text()="Register"]
	public HomePage(WebDriver driver) {
	this.driver = driver;
	PageFactory.initElements(driver, this);
	}

	public LoginPage navigateToLogin() {
		myAccount.click();
		loginLink.click();
		return new LoginPage(driver);
		
	}
	
	public RegistrationPagae navigateToRegister() {
		myAccount.click();
		RegisterLink.click();
		return new RegistrationPagae(driver);
		
	}
	
}

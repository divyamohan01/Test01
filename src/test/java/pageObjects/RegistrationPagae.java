package pageObjects;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegistrationPagae {

	private WebDriver driver;

	public RegistrationPagae(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "input-firstname")
	private WebElement txt_Firstname;

	@FindBy(id = "input-lastname")
	private WebElement txt_Lastname;

	@FindBy(id = "input-email")
	private WebElement txt_Email;

	@FindBy(id = "input-telephone")
	private WebElement txt_Telephone;

	@FindBy(id = "input-password")
	private WebElement txt_password;

	@FindBy(id = "input-confirm")
	private WebElement txt_confirm_password;

	@FindBy(xpath = "//input[@name=\"agree\"]")
	private WebElement cbox_agree;

	@FindBy(xpath = "//input[@value=\"Continue\"]")
	private WebElement btn_continue;

	@FindBy(xpath = "//h1[text()=\"Your Account Has Been Created!\"]")
	private WebElement msg_accountconfirmation;
	// action methods

	public void setFirstName(String firstname) {
		txt_Firstname.sendKeys(firstname);
	}
	
	public void setLastName(String lastname) {
		txt_Lastname.sendKeys(lastname);
	}

	public void setEmail(String email) {
		txt_Email.sendKeys(email);
	}
	
	public void setTelephone(String telephone) {
		txt_Telephone.sendKeys(telephone);
	}
	
	public void setpassword(String password) {
		txt_password.sendKeys(password);
	}
	
	public void setconfirmpassword(String password) {
		txt_confirm_password.sendKeys(password);
	}
	
	public void clickagree() {
		cbox_agree.click();
	}
	
	public void clickContinue() {
		btn_continue.click();
	}
	
	public void getAccountConfirmation() {
		boolean msg = msg_accountconfirmation.isDisplayed();
		Assert.assertTrue("Account Not Registered", msg);;
	}
}

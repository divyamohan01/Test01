package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AccountPage {

	private WebDriver driver;


	@FindBy(xpath = "//h2[text()='My Account']")
	private WebElement header;


	public AccountPage(WebDriver driver) {
	this.driver = driver;
	PageFactory.initElements(driver, this);
	}


	public boolean isAt() {
	try {
	return header.isDisplayed();
	} catch (Exception e) {
	return false;
	}
	}
}

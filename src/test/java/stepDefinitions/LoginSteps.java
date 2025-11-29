package stepDefinitions;

import java.time.Duration;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import factory.BaseClass;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.AccountPage;
import pageObjects.HomePage;
import pageObjects.LoginPage;

public class LoginSteps {
	
	private WebDriver driver;
	private HomePage home;
	private LoginPage login;
	private AccountPage account;

	@Given("User navigate to home page")
	public void user_navigate_to_home_page() {
	    System.out.println("Login1");
	    /*driver = new ChromeDriver();
	    //driver.get("https://tutorialsninja.com/demo/");
	    //driver.manage().window().maximize();
	    //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath("//span[text()='My Account']")).click();
		driver.findElement(By.linkText("Login")).click();
	     */
	    driver = BaseClass.getDriver();
	    home = new HomePage(driver);
	    login = home.navigateToLogin();
	
	}
	
	@When("User enters valid username  {string} and password {string}")
	public void user_enters_valid_username_and_password(String username, String password) {
		login.enterEmail(username);
		login.enterPassword(password);
		
		System.out.println("Login2");
		/*driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys("Divyahari1@gmail.com");
		driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys("Divya@1995");
		*/
	}

	
	@And("User clicks the login button")
	public void user_clicks_the_login_button() {
		System.out.println("Login3");
		//driver.findElement(By.xpath("//input[@value='Login']")).click();
		login.clickLogin();
	}

	@Then("User redirected to MyAccount page")
	public void user_redirected_to_my_account_page() {
		
		account = new AccountPage(driver);
		Assert.assertTrue("My Account header not displayed", account.isAt());
		
	}

}

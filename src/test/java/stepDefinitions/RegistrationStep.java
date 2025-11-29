package stepDefinitions;

import java.util.Map;

import org.openqa.selenium.WebDriver;

import factory.BaseClass;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.HomePage;
import pageObjects.RegistrationPagae;

public class RegistrationStep {
	private WebDriver driver;
	private HomePage hp; 
	private RegistrationPagae register;
	
	@Given("the user navigates to registration page")
	public void the_user_navigates_to_registration_page() {
		System.out.println("Login1");
		driver = BaseClass.getDriver();
		hp = new HomePage(driver);
		register = hp.navigateToRegister();
	}

	@When("the user enters the mandatory field with below inputs")
	public void the_user_enters_the_mandatory_field_with_below_inputs(io.cucumber.datatable.DataTable dataTable) {
		
		Map<String, String> datamap = dataTable.asMap(String.class, String.class);
		
		register.setFirstName(datamap.get("firstname"));
		register.setLastName(datamap.get("lastname"));
		register.setEmail(datamap.get("email"));
		register.setTelephone(datamap.get("telephone"));
		register.setpassword(datamap.get("password"));
		register.setconfirmpassword(datamap.get("password"));
		
	   	}

	@And("the user clicks on the privacy policy")
	public void the_user_clicks_on_the_privacy_policy() {
	register.clickagree();   
	}

	@And("the user clics on the Continue")
	public void the_user_clics_on_the_continue() {
	    register.clickContinue();
	    }

	@Then("the user deatils registered successfully")
	public void the_user_deatils_registered_successfully() {
	register.getAccountConfirmation();    
	
	}




}

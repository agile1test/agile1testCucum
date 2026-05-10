package stepDefs;

import org.testng.Assert;
import org.testng.asserts.SoftAssert;
import baseClasses.BaseTest;
import io.cucumber.java.en.*;

public class LoginSteps extends BaseTest {
	
	
	 	@Given("user is in the login page")
	    public void user_is_in_the_login_page() {
	 	
	    }

	    @When("user inserts email and password")
	    public void user_inserts_email_and_password() {
	    	login.insertEmail("aa@a.com");
	    	login.insertPassword("asdas3232");
	    }
	    
	    @When("user inserts invalid {string} and {string}")
	    public void user_inserts_invalid_email_and_password(String mail,String pass) {
	    	login.insertEmail(mail);
	    	login.insertPassword(pass);
	    }

	    @And("user clicks on login")
	    public void user_clicks_on_login() {
	    	login.clickLogin();
	    }

	    @Then("User should be logged in")
	    public void user_should_be_logged_in() {
	    	SoftAssert softAssert = new SoftAssert();
	    	softAssert.assertTrue(false);
	    	
	    	System.out.println("After Assert");
	    }

	    @And("user should be navigated to the dashboard")
	    public void user_should_be_navigated_to_the_dashboard() {
	    	Assert.assertTrue(false);
	    }
	    
	   
	
	
}

package stepDefinitions;


import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.HomePage;
import components.BaseTest;
import java.io.IOException;



public class LoginSteps extends BaseTest{

	private HomePage homePage;


	public LoginSteps() {
		homePage = new HomePage(driver);

	}
	@Given("I navigated on Home Page")
	public void I_navigated_on_Home_Page() throws IOException
	{homePage.goToHomePage();}

	@When("^Logged in with username (.+) and password (.+)$")
	public void logged_in_username_and_password(String username, String password)
	{
		homePage.clickUserMenu();
		homePage.signIbBtnDisplayed();
		homePage.loginUser(username,password);
	}

	@When("Try login without username and password")
	public void try_login_without_username_and_password()
	{
		homePage.clickUserMenu();
		homePage.LoginWithoutUsernamePassword();
	}

	@Then("Assert Login field errors")
    public void login_field_errors_is_displayed() throws Throwable {
   
    	homePage.veryLoginFieldError();
    	driver.close();
    }


	

    
	
	
	
	
	
}

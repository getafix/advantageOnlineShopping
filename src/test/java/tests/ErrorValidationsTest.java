package tests;

import org.testng.annotations.Test;
import components.BaseTest;
import pages.HomePage;

import java.io.IOException;


public class ErrorValidationsTest extends BaseTest {

	public ErrorValidationsTest(){
		homePage = new HomePage(driver);
	}

	@Test
	public void LoginErrorValidation() throws IOException, InterruptedException {
		homePage.goToHomePage();
		homePage.verifyAdvantageLinkDisplayed();
		homePage.clickUserMenu();
		homePage.signIbBtnDisplayed();
		homePage.LoginWithoutUsernamePassword();
		homePage.veryLoginFieldError();
	}
	


	
	

}

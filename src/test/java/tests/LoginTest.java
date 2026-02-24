package tests;

import org.testng.annotations.Test;
import components.BaseTest;
import pages.HomePage;

public class LoginTest extends BaseTest{

	public LoginTest(){
		homePage = new HomePage(driver);
	}

	@Test
	public void loginTest () {
		homePage.goToHomePage();
		homePage.verifyAdvantageLinkDisplayed();
		homePage.clickUserMenu();
		homePage.signIbBtnDisplayed();
		homePage.loginUser("Gopikrishna", "Gopi14kals");
		homePage.verifyLoginSuccess("Gopikrishna");

	}

}
	
	

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	
	
	
	
	
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		




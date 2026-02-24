package pages;

import driver.BaseBase;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateAccountPage extends BaseBase {

	WebDriver driver;

	public CreateAccountPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}


	@FindBy(xpath = "//h3[contains(.,'CREATE ACCOUNT')]")
	WebElement createAccountHeader;

	@FindBy(xpath = "//h3[contains(.,'ACCOUNT DETAILS')]")
	WebElement accountDetailsText;

	@FindBy(name="usernameRegisterPage")
	private WebElement userName;

	@FindBy(name="passwordRegisterPage")
	private WebElement password;

	@FindBy(name="confirm_passwordRegisterPage")
	private WebElement confirmPassword;

	@FindBy(name="emailRegisterPage")
	private WebElement email;

	@FindBy(name="first_nameRegisterPage")
	private WebElement firstName;

	@FindBy(name="last_nameRegisterPage")
	private WebElement lastName;

	@FindBy(name="phone_numberRegisterPage")
	private WebElement phone;

	@FindBy(name="countryListboxRegisterPage")
	private WebElement country;

	@FindBy(name="cityRegisterPage")
	private WebElement city;

	@FindBy(name="addressRegisterPage")
	private WebElement address;

	@FindBy(name="state_/_province_/_regionRegisterPage")
	private WebElement state;

	@FindBy(name="postal_codeRegisterPage")
	private WebElement postalCode;

	@FindBy(name="allowOffersPromotion")
	private WebElement promotionCheckBox;

	@FindBy(name="i_agree")
	private WebElement agreeCheckBox;

	@FindBy(id="register_btn")
	WebElement register;

	@FindBy(xpath = "//a[contains(.,'ALREADY HAVE AN ACCOUNT?')]")
	WebElement haveAccountLink;



	
	public void createAccount(String userName, String password,String email,String firstName, String lastName,String phone,String country, String city,String address, String state, String postalCode)
	{
		waitForWebElementToAppear(createAccountHeader);
		this.userName.sendKeys(userName);
		this.email.sendKeys(email);
		this.password.sendKeys(password);
		confirmPassword.sendKeys(password);
		this.firstName.sendKeys(firstName);
		this.lastName.sendKeys(lastName);
		this.phone.sendKeys(phone);
		this.country.sendKeys(country);
		this.city.sendKeys(city);
		this.address.sendKeys(address);
		this.state.sendKeys(state);
		this.postalCode.sendKeys(state);
		agreeCheckBox.click();
		register.click();

	}


	


	
	
	
	
	
	
	
	

	
	
	
	
	
	
	
}

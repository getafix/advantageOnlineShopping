package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import driver.BaseBase;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import java.time.Duration;

public class HomePage extends BaseBase {

	WebDriver driver;
	
	public HomePage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}

	By signInBtn = By.id("sign_in_btn");

	@FindBy(id="hrefUserIcon")
	private WebElement userIcon;

	@FindBy(id="username")
	private WebElement userNameField;

	@FindBy(name="password")
	private WebElement passwordField;

	@FindBy(name="remember_me")
	WebElement rememberMeCheckBox;

	@FindBy(id="sign_in_btn")
	WebElement signIn;

	@FindBy(xpath = "//a[contains(.,'dvantage')]")
	WebElement advantageHeader;

	public void goToHomePage()
	{
		driver.get("https://www.advantageonlineshopping.com/");
	}

	public void clickUserMenu()
	{
		userIcon.click();
	}
	
	public void loginUser(String user, String password)
	{
		userNameField.sendKeys(user);
		passwordField.sendKeys(password);
		rememberMeCheckBox.click();
		signIn.click();
		}



	public void verifyLoginSuccess(String user)
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(@class, 'containMiniTitle') and contains(text(), "+ user +")]")));
	}

	public void veryLoginFieldError()
	{
		verifyInvalidLoginErrorMessage("Username field is required");
		verifyInvalidLoginErrorMessage("Password field is required");
	}


	public void LoginWithoutUsernamePassword()
	{
		userNameField.sendKeys("");
		passwordField.sendKeys("");
		rememberMeCheckBox.click();

	}


	public void verifyAdvantageLinkDisplayed()
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(),'dvantage')]")));

	}

	public void signIbBtnDisplayed()
	{
		signIn.isDisplayed();
	}
	
	
	
	
	
	
	

	
	
	
	
	
	
	
}

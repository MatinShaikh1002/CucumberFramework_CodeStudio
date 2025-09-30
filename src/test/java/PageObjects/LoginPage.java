package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class LoginPage {


	WebDriver driver;

	// Constructor
	public  LoginPage(WebDriver driver) {

		driver=driver;
		PageFactory.initElements(driver, this);	

	}

	// Web Objects
	@FindBy(id="Email")
	WebElement txtEmail;

	@FindBy(id="Password")
	WebElement txtPwd;

	@FindBy(xpath = "//button[@class='button-1 login-button']")
	WebElement btnLogin;
	
	@FindBy(xpath ="//*[@id='navbarText']/ul/li[3]/a")
	WebElement btnLogout;
	
	@FindBy(xpath="//div[@class='message-error validation-summary-errors']")
	WebElement errorMsg;

	// Web Actions

	public void enterEmail(String email) throws InterruptedException {

		txtEmail.clear();
		txtEmail.sendKeys(email);
		Thread.sleep(3000);
	}


	public void enterPassword(String pass) throws InterruptedException {

		txtPwd.clear();
		txtPwd.sendKeys(pass);
		Thread.sleep(3000);
	}


	public void clickLoginButton() throws InterruptedException {

		btnLogin.click();
		Thread.sleep(3000);
	}

	
	public void clickLogout() throws InterruptedException {
		
		btnLogout.click();
		Thread.sleep(3000);
	}
	
	public String loginErrorMessage() {
		
		String message=errorMsg.getText();
		return message;
	}
	
}

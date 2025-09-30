package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CustomerPage {


	//1. Web driver initialization

	WebDriver driver;


	//2. Constrcutor

	public CustomerPage(WebDriver driver) {

		driver=driver;
		PageFactory.initElements(driver, this);

	}


	//3. Web Objects

	@FindBy(xpath="(//a[@class='nav-link']/p[contains(text(),'Customers')])[1]")
	WebElement CustomerMenu;

	@FindBy(xpath="//a[@href='/Admin/Customer/List']/p")
	WebElement CustomerSubMenu;

	@FindBy(xpath="//a[@href='/Admin/Customer/Create']")
	WebElement Btn_AddNew;

	// Fill Info-----------------------------

	@FindBy(id = "Email")
	WebElement txt_Email;

	@FindBy(id="Password")
	WebElement txt_password;

	@FindBy(id="FirstName")
	WebElement txt_fName;

	@FindBy(id="LastName")
	WebElement txt_lName;

	@FindBy(id="Gender_Male")
	WebElement gender;

	@FindBy(id="Company")
	WebElement txt_Company;

	@FindBy(id="IsTaxExempt")
	WebElement checkBox_IsTaxExempt;
	
	@FindBy(xpath="//button[@name='save']")
	WebElement btn_Save;

	@FindBy(xpath="//div[@class='alert alert-success alert-dismissable']")
	WebElement saveMessage;




	public void click_CustomerMenu() {

		CustomerMenu.click();
	}

	public void click_CustomerSubMenu() {

		CustomerSubMenu.click();
	}

	public void click_addNewButton() {

		Btn_AddNew.click();

	}

	


	//-----------Add new customers details----------


	public void enterEmail(String email) {

		txt_Email.sendKeys(email);
	}


	public void enterPassword(String password) {

		txt_password.sendKeys(password);

	}

	public void enterFirstName(String fname) {

		txt_fName.sendKeys(fname);
	}

	public void enterLastName(String lname) {

		txt_lName.sendKeys(lname);
	}


	public void selectGender() {
		
		gender.click();
	}

	public void enterCompanyName(String companyName) {
		
		txt_Company.sendKeys(companyName);
	}

	public void click_checkBox_IsTaxExempt() {
		
		checkBox_IsTaxExempt.click();
	}
	
	
	public void click_SaveButton() {
		
		btn_Save.click();
	}
	
	public String verify_SaveMessage() {
		
		return saveMessage.getText();
	}
	
}

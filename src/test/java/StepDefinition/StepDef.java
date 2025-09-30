package StepDefinition;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import PageObjects.CustomerPage;
import PageObjects.LoginPage;
import PageObjects.SearchCustomerPage;
import Utilities.ReadConfig;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeStep;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;
/*Child class of Baseclass*/




public class StepDef extends BaseClass{

/*public WebDriver driver;
public LoginPage loginpage;
public CustomerPage customerpage;
public SearchCustomerPage searchcustpage;
public ReadConfig readconfig;*/


//**************Login Step Definition************************************

// Hooks
@Before
public void setup() {
	System.out.println("Before hook executed....");
	
	log=LogManager.getLogger("StepDef");
	
	// ReadConfig class object is created
	readconfig=new ReadConfig();
	String browser=readconfig.getBrowser();
	
	// Switch case statement
	switch (browser.toLowerCase()) {
	
	case "chrome":
		
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		break;

	case "firefox":
		
		WebDriverManager.firefoxdriver().setup();
		driver=new FirefoxDriver();
		
	default:
		System.out.println("No browser is present");
		break;
	}
	
	
	
	
	log.info("Chrome browser launched");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
}

	@Given("User launch chrome browser")
	public void user_launch_chrome_browser() {
	
		
		loginpage=new LoginPage(driver);
		customerpage=new CustomerPage(driver);
		searchcustpage=new SearchCustomerPage(driver);
	}

	@When("User enters URL {string}")
	public void user_enters_URL(String url) {

		driver.get(url);
		log.info("URL of the application is opened");
		
	}

	@When("User enters email id {string}")
	public void user_enters_email_id(String emailId) throws InterruptedException {

		loginpage.enterEmail(emailId);
		log.info("Entering the email id");
		
	}

	@When("User enters password {string}")
	public void user_enters_password(String password) throws InterruptedException {

		loginpage.enterPassword(password);
		log.info("Entering the password");
	}

	@When("User click on Login button")
	public void user_click_on_Login_button() throws InterruptedException {

		loginpage.clickLoginButton();
		log.info("Clicking on Login button");
		Thread.sleep(5000);
		
	}

	@Then("Page title should be {string}")
	public void page_title_should_be(String expPageTitle) {
		
		String actualTitle=driver.getTitle();
		if(actualTitle.contains(expPageTitle)) {
			
			Assert.assertTrue(true); //pass
		}
		else {
			
			Assert.assertTrue(false); //false
			
		}

	}

	@When("User clicks on Logout button")
	public void user_clicks_on_Logout_button() throws InterruptedException {

		loginpage.clickLogout();
	
	}

	@Then("Close browser")
	public void close_browser() {

		driver.quit();
	}


	@Then("Page error should be displayed {string}")
	public void page_error_should_be_displayed(String errorMessage) {
	    
		String actualErrorMsg=loginpage.loginErrorMessage();
		if(actualErrorMsg.contains(errorMessage)) {
			
			Assert.assertTrue(true);
		}
		else {
			
			Assert.assertTrue(false);
		}
		
	}
	
	
	//************* Customer Step Definition**************************
	
	@When("User click on Customers menu")
	public void user_click_on_Customers_menu() {
	   
		
		customerpage.click_CustomerMenu();
	}
	
	@When("User click on Customers menu item")
	public void user_click_on_Customers_menu_item() {
	    
		customerpage.click_CustomerSubMenu();
	}

	@When("User click on Add New button")
	public void user_click_on_Add_New_button() throws InterruptedException {
	    
		customerpage.click_addNewButton();
		Thread.sleep(5000);
		
	}
	
	
	@Then("User can view the page title {string}")
	public void user_can_view_the_page_title(String exp_pageTitle) {
	    
		String actual_pageTitle=driver.getTitle();
		
		if(actual_pageTitle.equals(exp_pageTitle)) {
			
			Assert.assertTrue(true);
		}
		
		else {
			
			Assert.assertTrue(false);
		}
		
	}
	
	@When("User fill all the cutomer details")
	public void user_fill_all_the_cutomer_details() {
	   
		customerpage.enterEmail(generateEmail()+"@gmail.com");
		customerpage.enterPassword("Test@1234");
		customerpage.enterFirstName("Prachi");
		customerpage.enterLastName("Gupta");
		customerpage.selectGender();
		customerpage.enterCompanyName("Automation");
		customerpage.click_checkBox_IsTaxExempt();
		
		
	}
	
	@When("user click on save button")
	public void user_click_on_save_button() throws InterruptedException {
	 
		customerpage.click_SaveButton();
		Thread.sleep(5000);
	}
	
	
	@Then("user can see the message {string}")
	public void user_can_see_the_message(String saveMessage) {
	 
		String actual_saveMsg=customerpage.verify_SaveMessage();
		System.out.println("actual_saveMsg"+actual_saveMsg);
		
		if(actual_saveMsg.contains(saveMessage)) {
			
			Assert.assertTrue(true);
		}
		
		else {
			
			Assert.assertTrue(false);
			
		}
		
	}
	

	//------------------Search Customer Email----------------------
	@When("Enter customers email address {string}")
	public void enter_customers_email_address(String enterEmailAdd) {
	    
		searchcustpage.enterEmail(enterEmailAdd);
		
	}

	@When("Click on search button")
	public void click_on_search_button() throws InterruptedException {
	   
		searchcustpage.clickSearchButton();
		
		
	}

	@Then("user should found email in the search table {string}")
	public void user_should_found_email_in_the_search_table(String expEmail) {
		
		searchcustpage.SearchEmail(expEmail);
			
	}


	@Then("Close the browser")
	public void close_the_browser() {
	   
		driver.quit();
	}
	
	
	/*@After
	public void tearDown(Scenario sc) throws IOException {
		System.out.println("After hook executed....");
		
		if(sc.isFailed()==true) {
			
			// TakesScreenshot code
			
			TakesScreenshot takesscreenshot=((TakesScreenshot)driver);
			
			// getScreenshotAs create an image 
			File srcFile=takesscreenshot.getScreenshotAs(OutputType.FILE);
			
			// Move the file to dest
			File destFile=new File("C:\\Users\\shaik\\eclipse-workspace\\Masters_CucumberFramewrok_CodeStudio\\Screenshot\\FailedScreenshot.png");
			
			FileUtils.copyFile(srcFile, destFile);
			
			
		}
		
		driver.quit();
	}*/
	
	
		@AfterStep
		
		// Take screenshot and attach to the extent report
		public void addScreenshot(Scenario scenario) {
			
			final byte[] screenshot=((TakesScreenshot)driver).getScreenshotAs(OutputType.BYTES);
			scenario.attach(screenshot, "image/png", scenario.getName());
			
			
		}
	
	
	
	
	
}

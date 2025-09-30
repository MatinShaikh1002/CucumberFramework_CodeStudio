package StepDefinition;

import org.apache.commons.lang.RandomStringUtils;
import org.openqa.selenium.WebDriver;

import PageObjects.CustomerPage;
import PageObjects.LoginPage;
import PageObjects.SearchCustomerPage;
import Utilities.ReadConfig;

import org.apache.logging.log4j.*;

public class BaseClass {
	
	
	// Common Variables:
	public WebDriver driver;
	public LoginPage loginpage;
	public CustomerPage customerpage;
	public SearchCustomerPage searchcustpage;
	public static Logger log;
	public ReadConfig readconfig;
	
	
	// Generate random email
	public String generateEmail() {
		
		String randomString=RandomStringUtils.randomAlphabetic(5);
		return randomString;
	}
	
	

}

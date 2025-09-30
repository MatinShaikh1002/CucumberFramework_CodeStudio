package PageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.junit.*;


public class SearchCustomerPage {


	// Driver Initialization
	WebDriver driver;

	// Constructor

	public SearchCustomerPage(WebDriver driver) {

		this.driver=driver;
		PageFactory.initElements(driver, this);

	}

	// Web Objects

	@FindBy(id="SearchEmail")
	WebElement searchEmail;

	@FindBy(id="search-customers")
	WebElement searchButton;

	@FindBy(xpath="//table[@id='customers-grid']//tbody/tr")
	List<WebElement> rowsList;


	public void enterEmail(String expectedEmail) {

		searchEmail.sendKeys(expectedEmail);
	}

	public void clickSearchButton() throws InterruptedException {

		searchButton.click();
		Thread.sleep(5000);
	}

	public void SearchEmail(String email) {

		for(int i=1;i<=rowsList.size();i++) {

			WebElement WebEmail=driver.findElement(By.xpath("//table[@id='customers-grid']/tbody/tr["+i+"]/td[2]"));
			String actualEmail=WebEmail.getText();
			System.out.println("actualEmail-->"+actualEmail);
			
			
			if(actualEmail.equals(email)) {
				
				Assert.assertTrue(true);
			}
			
			else {
				
				Assert.assertTrue(false);
			}
		}

	}
}
















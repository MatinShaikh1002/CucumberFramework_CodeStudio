Feature: Login
	
@Sanity
Scenario Outline: Data driven testing for valid Login functionality
	
	Given User launch chrome browser
	When User enters URL "https://admin-demo.nopcommerce.com/login"
	And  User enters email id "<email>"  
	And User enters password "<password>"
	And User click on Login button
	Then Page title should be "Dashboard / nopCommerce administration"
	When User clicks on Logout button
	Then Page title should be "nopCommerce demo store. Login"
	And Close the browser
	
Examples:
|email|password|
			
			|admin123@yourstore.com|admin|
		
	
	

Scenario Outline: Data driven testing for In-Valid Login functionality
	
	Given User launch chrome browser
	When User enters URL "https://admin-demo.nopcommerce.com/login"
	And  User enters email id "<email>"  
	And User enters password "<password>"
	And User click on Login button
	Then Page error should be displayed "Login was unsuccessful"
	And Close the browser
	
	
Examples:
|email|password|
			
			|Test1@yourstore.com|Test1|
			|Test2@yourstore.com|Test2|	
	
	
	
	
	
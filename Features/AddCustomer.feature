

Feature: Customer

Background:Common steps for all test scenarios

Given User launch chrome browser
When User enters URL "https://admin-demo.nopcommerce.com/login" 
And User enters email id "admin@yourstore.com"
And User enters password "admin"
When User click on Login button
Then Page title should be "Dashboard / nopCommerce administration"


Scenario: Add new customer
When User click on Customers menu
And User click on Customers menu item
And User click on Add New button
Then User can view the page title "Add a new customer / nopCommerce administration"
When User fill all the cutomer details
And user click on save button
Then user can see the message "The new customer has been added successfully."
And Close the browser


Scenario: Search Customer Email
When User click on Customers menu
And User click on Customers menu item
And Enter customers email address "33s992zc@gmail.com"
And Click on search button
Then user should found email in the search table "steve_gates@nopCommerce.com"
And Close the browser


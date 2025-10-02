Feature: SauceDemo Login  

Scenario: Scucessful login with valid credentials 
Given user is on login page
When user enters username "standard_user" and password "secret_sauce"
And clicks login button
Then user should see products page

Scenario: User adds a Product to the cart 

When User adds "Sauce Labs Backpack" to the cart
Then The cart badge should show "1"

Scenario: User Logout Sucessfully  

When User clicks on the Menu
And User click on the logout
Then User should be redirected to the login page

Feature: Login Page Automation of Orange HRM Page
Scenario: Validate the login page with valid credentials
Given user is on login page
When user enters valid username and password
And user clicks on Login button
Then user should be navigated to homepage
And close the browser
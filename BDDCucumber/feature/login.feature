Feature: Validate Login Functionality


Scenario: Validate login functionality with valid username and password
  Given User is on Login page
  When User Enter username "test@gmail.com"
  And User Enter Password "56fgg"
  Then Click on login button

Scenario Outline: validate login functionality with  valid usernames and passwords

Given  User is on Login page
When   User Enter usernames"<username>"
And    User Enter Passwords"<password>"
Then   Click on login button

Examples:
|username|password|
|df@gmail.com|fgg56|
|ash@gmail.com|fyhy6|






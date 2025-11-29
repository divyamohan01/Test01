Feature: Validate login functionality

@sanity
Scenario: User able to login with valid credentisals
Given User navigate to home page
When User enters valid username  "Divyahari12@gmail.com" and password "Divya@1995"
And User clicks the login button
Then User redirected to MyAccount page

@Regression
Scenario Outline: User able to login with valid credentisals
Given User navigate to home page
When User enters valid username  "<username>" and password  "<password>"
And User clicks the login button
Then User redirected to MyAccount page


Examples:

| username 	|	password |
| Divyahari1@gmail.com	|	Divya@1995 |
| Divyahari1@gmail.com 	|	Divya@123 |



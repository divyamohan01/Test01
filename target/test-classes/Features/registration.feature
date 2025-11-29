Feature: Validate registration page

@sanity @regression
Scenario: Successfully Register with user details
Given the user navigates to registration page
When the user enters the mandatory field with below inputs
| firstname | Divya |
| lastname | Mohan |
| email | Divh5@gmail.com |
| telephone | 23434242 |
| password | Divya@1995 |
And the user clicks on the privacy policy
And the user clics on the Continue
Then the user deatils registered successfully
Feature: ATM Withdrawl 

Scenario: Withdraw money successfully

Given I am logged in
And my account has a balance of $100
When I withdraw $30
Then my account balance should be $70

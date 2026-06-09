Feature: Accounts Functionality

Background:
Given User is logged into Salesforce
And User clicks Accounts tab

Scenario: Create New Account
When User clicks New Account button
And User enters Account Name as "VeenaAccount"
And User selects Account Type as "Technology Partner"
And User selects Customer Priority as "High"
And User clicks Save Account button
Then Account should be created successfully

Scenario: Create New View
When User clicks Create New View link
And User enters View Name as "MyAccounts"
And User enters View Unique Name as "MyAccounts"
And User clicks Save View button
Then View should be created successfully

Scenario: Edit Existing View
When User selects View Name as "MyAccounts"
And User clicks Edit View link
And User changes View Name to "UpdatedAccounts"
And User selects Filter Field as "Account Name"
And User selects Operator as "contains"
And User enters Filter Value as "a"
And User clicks Save View button
Then View should be updated successfully

Scenario: Merge Accounts
When User clicks Merge Accounts link
And User enters Account Name for merge as "test"
And User clicks Find Accounts button
And User selects first two accounts
And User clicks Next button
And User clicks Merge button
Then Accounts should be merged successfully

Scenario: Create Account Report
When User clicks Accounts with last activity greater than 30 days report
And User selects Create Date field
And User selects Today's Date in From Date
And User selects Today's Date in To Date
And User clicks Run Report button
And User enters Report Name as "AccountReport"
And User enters Report Unique Name as "AccountReport"
And User clicks Save and Run Report button
Then Report should be generated successfully

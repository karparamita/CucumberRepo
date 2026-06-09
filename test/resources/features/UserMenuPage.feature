Feature: User Menu Functionality

Background:
Given User is logged into Salesforce

Scenario: Verify My Settings Option
When User clicks on user menu dropdown
And User selects "My Settings"
And User clicks Personal link
And User clicks Login History link
And User clicks Download Login History
And User clicks Display & Layout link
And User clicks Customize My Tabs link
And User selects "Salesforce Chatter" from Custom App dropdown
And User selects "Reports" from Available Tabs
And User clicks Add button
And User enters Email Name as "admin"
And User enters Email Address as "[veena@test.com](mailto:veena@test.com)"
And User selects Automatic BCC option
And User clicks Save button
And User clicks Calendar & Reminders link
And User clicks Activity Reminders link
And User clicks Open a Test Reminder button
Then Test Reminder popup should be displayed

Scenario: Verify Developer Console Option
When User clicks on user menu dropdown
And User selects "Developer Console"
Then Developer Console window should be displayed
When User closes Developer Console window
Then Developer Console window should be closed

Scenario: Verify Logout Option
When User clicks on user menu dropdown
And User selects "Logout"
Then User should be logged out successfully

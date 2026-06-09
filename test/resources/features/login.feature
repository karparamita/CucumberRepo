Feature: Login functionality

  Scenario: Valid login
    Given user launches the browser
    And user opens the login page
    When user enters username "admin"
    And user enters password "admin123"
    And user clicks login button
    Then user should see the dashboard

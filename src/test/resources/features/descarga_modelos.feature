Feature: Automated E2E Flow on Printables with Cucumber

  Background:
    Given the user navigates to the Printables main page and bypasses the firewall

  @DownloadModel
  Scenario: 1. Negative Testing - Failed login attempt with invalid credentials
    When the user tries to login with incorrect credentials
      | email              | password    |
      | incorrect_qa@fs.com | FakePassword123 |
    Then an error message should be displayed or access should be denied

  @DownloadModel
  Scenario: 2. Positive Testing - Complete End-to-End Flow (Login, Search, Verify and Download)
    When the user enters valid credentials from the configuration file
    Then the system should validate that the login was successful

    When the user searches for the model and applies advanced filters
    Then the page should transition to the results list

    When the user selects the target model
    Then the system verifies that the author link matches the expected profile

    When the user clicks on the download files button
    Then the system starts the download and waits for it to complete on disk
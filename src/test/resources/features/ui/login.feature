@ui @login
Feature: Login functionality of Swag Labs

  Background:
    Given the user is on the Swag Labs login page

  @smoke @positive
  Scenario: Successful login with valid credentials
    When the user logs in with valid credentials
    Then the products page should be displayed

  @negative @datadriven
  Scenario Outline: Login fails for spreadsheet case <case>
    When the user logs in using spreadsheet case "<case>"
    Then the login error should match the spreadsheet

    Examples:
      | case             |
      | locked           |
      | wrong_password   |
      | missing_username |
      | missing_password |
      | unknown_user     |
      | both_blank       |

  @regression
  Scenario: User can log out after logging in
    When the user logs in with valid credentials
    And the user logs out
    Then the login page should be displayed

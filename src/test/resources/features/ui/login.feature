@ui @login
Feature: Login functionality of Swag Labs

  Background:
    Given the user is on the Swag Labs login page

  @smoke @positive
  Scenario: Successful login with valid credentials
    When the user logs in with valid credentials
    Then the products page should be displayed

  @negative
  Scenario Outline: Login fails with invalid data
    When the user logs in with username "<username>" and password "<password>"
    Then the error message "<error>" should be displayed

    Examples:
      | username        | password     | error                                                                     |
      | locked_out_user | secret_sauce | Epic sadface: Sorry, this user has been locked out.                       |
      | standard_user   | wrong_pass   | Epic sadface: Username and password do not match any user in this service |
      |                 | secret_sauce | Epic sadface: Username is required                                        |
      | standard_user   |              | Epic sadface: Password is required                                        |

  @regression
  Scenario: User can log out after logging in
    When the user logs in with valid credentials
    And the user logs out
    Then the login page should be displayed

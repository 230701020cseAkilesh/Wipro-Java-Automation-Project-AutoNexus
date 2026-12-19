@ui @shopping
Feature: Shopping cart and checkout on Swag Labs

  Background:
    Given the user is on the Swag Labs login page
    And the user logs in with valid credentials

  @smoke
  Scenario: Add a product to the cart
    When the user adds "Sauce Labs Backpack" to the cart
    Then the cart badge should show "1"
    When the user opens the cart
    Then the cart should contain "Sauce Labs Backpack"

  @regression
  Scenario: Sort products by price from low to high
    When the user sorts products by "Price (low to high)"
    Then the products should be sorted by price in ascending order

  @e2e @regression
  Scenario: Complete an end-to-end purchase
    When the user adds "Sauce Labs Bike Light" to the cart
    And the user opens the cart
    Then the cart should contain "Sauce Labs Bike Light"
    When the user proceeds to checkout
    And the user enters checkout details "Akilesh" "Prasad" "600001"
    And the user finishes the order
    Then the order confirmation message "Thank you for your order!" should be displayed

  @regression
  Scenario: Sort products by price from high to low
    When the user sorts products by "Price (high to low)"
    Then the products should be sorted by price in descending order

  @regression
  Scenario: Remove a product from the cart
    When the user adds "Sauce Labs Backpack" to the cart
    And the user opens the cart
    Then the cart should contain "Sauce Labs Backpack"
    When the user removes "Sauce Labs Backpack" from the cart
    Then the cart should be empty

@ui @hybrid
Feature: Hybrid UI + API check

  @smoke
  Scenario: Verify the backend API is healthy and then log in through the UI
    When the user sends a GET request to fetch all posts
    Then the response status code should be 200
    Given the user is on the Swag Labs login page
    When the user logs in with valid credentials
    Then the products page should be displayed

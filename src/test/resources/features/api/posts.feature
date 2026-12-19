@api
Feature: Posts REST API (JSONPlaceholder)

  @smoke
  Scenario: Get all posts
    When the user sends a GET request to fetch all posts
    Then the response status code should be 200
    And the response should contain 100 posts

  @regression
  Scenario Outline: Get a single post by id
    When the user sends a GET request to fetch post with id <id>
    Then the response status code should be 200
    And the response field "id" should be "<id>"
    And the response should match the post JSON schema

    Examples:
      | id |
      | 1  |
      | 5  |
      | 10 |

  @smoke
  Scenario: Create a new post
    When the user creates a post with the following details
      | userId | title          | body                         |
      | 1      | Wipro Capstone | Hybrid automation framework  |
    Then the response status code should be 201
    And the response field "title" should be "Wipro Capstone"
    And the response field "userId" should be "1"

  @regression
  Scenario: Update an existing post
    When the user updates post 1 with the following details
      | userId | title         | body                |
      | 1      | Updated title | Updated body text   |
    Then the response status code should be 200
    And the response field "title" should be "Updated title"

  @regression
  Scenario: Delete a post
    When the user deletes post with id 1
    Then the response status code should be 200

  @negative
  Scenario: Requesting a post that does not exist returns 404
    When the user sends a GET request to fetch post with id 99999
    Then the response status code should be 404

  @regression
  Scenario: API responds quickly
    When the user sends a GET request to fetch all posts
    Then the response status code should be 200
    And the response time should be less than 5000 ms

  @regression
  Scenario: Partially update a post title using PATCH
    When the user patches post 1 with title "AutoNexus PATCH test"
    Then the response status code should be 200
    And the response field "title" should be "AutoNexus PATCH test"
    And the response field "id" should be "1"
    And the response field "userId" should be "1"
    And the response should match the post JSON schema

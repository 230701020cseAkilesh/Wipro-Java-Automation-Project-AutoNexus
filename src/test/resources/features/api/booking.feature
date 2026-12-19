@api @booking
Feature: Authenticated booking API lifecycle

  @regression @booking-live
  Scenario: Create, retrieve, update, patch and delete a booking
    Given a valid booking API session
    When a new unique booking is created
    Then the booking can be retrieved with its original details
    When the booking is fully updated
    And the booking name is partially updated
    Then deleting the booking makes it unavailable

  @negative
  Scenario: Invalid booking credentials are rejected
    When invalid booking API credentials are submitted
    Then the booking API rejects authentication

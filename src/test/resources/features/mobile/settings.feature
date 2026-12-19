@mobile
Feature: Android mobile automation with Appium

  # Excluded from the default run. Start an emulator + Appium first, then:
  #   mvn test -Dcucumber.filter.tags="@mobile"
  @smoke
  Scenario: Android Settings app opens and shows connectivity options
    Given the Android Settings app is launched
    Then the Settings home screen should show connectivity options

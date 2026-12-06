@Login
Feature: Verifying the Login Page

  Background: 
    Given User is on the Sample Page
    When User clicks the Join now button

  # Scenario 1 : Validating Login Page with Existing Credentials
  Scenario Outline: Validating Login Page with Existing Credentials
    When User enters the Existing Account details "<username>","<password>"
    And User clicks the Login button
    Then User should see the Starexch Home Page "This username is already taken"

    Examples: 
      | username |  | password  |
      | Naresh27 |  | Naresh@27 |

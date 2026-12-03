@registration
Feature: Verifying the Registration Page

  Background: 
    Given User is on the Starexch Page
    When User clicks the Join now button

  # Scenario 1 : Validating Registration Page with Existing Credentials
  Scenario Outline: Validating Registration Page with Existing Credentials
    When User enters the Existing Account details "<username>","<email>","<password>","<phone_Number>"
    And User clicks the Register button
    Then User should see the Starexch Home Page "This username is already taken"

    Examples: 
      | username | email                      | password  | phone_Number |
      | Naresh27 | nareshkumar27894@gmail.com | Naresh@27 |   8220273002 |

  # Scenario 2 : Validating Registration Page without Credentials
  Scenario: Validating Registration Page without Credentials
    When User clicks the Resgister button Without any Credentials entered

  # Scenario 3 : Validating Registration Page with Invalid Email name
  Scenario Outline: Validating Registration Page with Invalid Email name
    When User enters the invalid email Account "<username>","<email>","<password>","<phone_Number>"
    And User clicks the Register button with invalid email
    Then User should see the error message of invalid email "Email address provided is invalid"

    Examples: 
      | username | email                      | password  | phone_Number |
      | Naresh27 | nareshkumar27895@gmail.com | Naresh@27 |   8220273002 |

  # Scenario 4 : Validating Registration Page with Invalid Phone number
  Scenario Outline: Validating Registration Page with Invalid Phone number
    When User enters the invalid phone number "<username>","<email>","<password>","<phone_Number>"
    And User clicks the Register button with invalid phone number
    Then User should see the error message of invalid phone number "The phone must be at least 10 characters."

    Examples: 
      | username | email                      | password  | phone_Number |
      | Naresh27 | nareshkumar27894@gmail.com | Naresh@27 |   9876543210 |

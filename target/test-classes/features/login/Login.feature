@login @regression
Feature: Login Functionality
  As a registered user
  I want to log in to the application
  So that I can access my account

  Background:
    Given the user is on the login page

  @smoke
  Scenario: Successful login with valid credentials
    When the user enters username "standard_user"
    And the user enters password "secret_sauce"
    And the user clicks the login button
    Then the user should be redirected to the dashboard
    And the dashboard title should be "Products"

  @negative
  Scenario: Login with invalid password
    When the user enters username "standard_user"
    And the user enters password "wrong_password"
    And the user clicks the login button
    Then an error message "Epic sadface: Username and password do not match" should be displayed

  @negative
  Scenario: Login with empty username
    When the user enters username ""
    And the user enters password "secret_sauce"
    And the user clicks the login button
    Then an error message "Epic sadface: Username is required" should be displayed

  @negative
  Scenario: Login with empty password
    When the user enters username "standard_user"
    And the user enters password ""
    And the user clicks the login button
    Then an error message "Epic sadface: Password is required" should be displayed

  @negative
  Scenario: Login with locked out user
    When the user enters username "locked_out_user"
    And the user enters password "secret_sauce"
    And the user clicks the login button
    Then an error message "Epic sadface: Sorry, this user has been locked out." should be displayed

  @data-driven
  Scenario Outline: Login with multiple credential sets
    When the user enters username "<username>"
    And the user enters password "<password>"
    And the user clicks the login button
    Then the login result should be "<result>"

    Examples:
      | username         | password     | result  |
      | standard_user    | secret_sauce | success |
      | problem_user     | secret_sauce | success |
      | performance_glitch_user | secret_sauce | success |
      | locked_out_user  | secret_sauce | failure |
      | invalid_user     | wrong_pass   | failure |

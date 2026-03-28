@cart @regression
Feature: Shopping Cart
  As a logged-in user
  I want to manage items in my shopping cart
  So that I can purchase products

  Background:
    Given the user is logged in as "standard_user" with password "secret_sauce"

  @smoke
  Scenario: Add single item to cart
    When the user adds "Sauce Labs Backpack" to the cart
    Then the cart should contain 1 item
    And the cart should contain "Sauce Labs Backpack"

  Scenario: Add multiple items to cart
    When the user adds "Sauce Labs Backpack" to the cart
    And the user adds "Sauce Labs Bike Light" to the cart
    Then the cart should contain 2 items

  Scenario: Remove item from cart page
    Given the user has "Sauce Labs Backpack" in the cart
    When the user navigates to the cart page
    And the user removes "Sauce Labs Backpack" from the cart
    Then the cart should be empty

  Scenario: Continue shopping from cart
    Given the user has "Sauce Labs Backpack" in the cart
    When the user navigates to the cart page
    And the user clicks "Continue Shopping"
    Then the user should be on the products page

  @smoke
  Scenario: Proceed to checkout from cart
    Given the user has "Sauce Labs Backpack" in the cart
    When the user navigates to the cart page
    And the user clicks "Checkout"
    Then the checkout information page should be displayed

  Scenario: Complete checkout flow
    Given the user has "Sauce Labs Backpack" in the cart
    When the user navigates to the cart page
    And the user clicks "Checkout"
    And the user enters first name "Sathya"
    And the user enters last name "Tester"
    And the user enters postal code "560037"
    And the user clicks "Continue"
    Then the checkout overview page should be displayed
    When the user clicks "Finish"
    Then the order confirmation message "Thank you for your order!" should be displayed

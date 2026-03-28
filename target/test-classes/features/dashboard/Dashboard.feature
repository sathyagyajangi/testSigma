@dashboard @regression
Feature: Dashboard / Products Page
  As a logged-in user
  I want to view the products on the dashboard
  So that I can browse and add items to my cart

  Background:
    Given the user is logged in as "standard_user" with password "secret_sauce"

  @smoke123
  Scenario: Dashboard displays products after login
    Then the products list should be visible
    And at least 1 product should be displayed

  @smoke
  Scenario: Sort products by price low to high
    When the user selects sort option "Price (low to high)"
    Then products should be sorted by price in ascending order

  Scenario: Sort products by name A to Z
    When the user selects sort option "Name (A to Z)"
    Then products should be sorted alphabetically in ascending order

  Scenario: Add product to cart from dashboard
    When the user clicks "Add to cart" for product "Sauce Labs Backpack"
    Then the cart badge count should be "1"

  Scenario: Remove product from cart on dashboard
    When the user clicks "Add to cart" for product "Sauce Labs Backpack"
    And the user clicks "Remove" for product "Sauce Labs Backpack"
    Then the cart badge should not be visible

  Scenario: Navigate to product detail page
    When the user clicks on product name "Sauce Labs Backpack"
    Then the product detail page should be displayed
    And the product name "Sauce Labs Backpack" should be visible on the detail page

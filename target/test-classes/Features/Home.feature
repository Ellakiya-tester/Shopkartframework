Feature: ShopKart home page

  Background:
    Given the user is on the ShopKart home page

  Scenario: Home page loads correctly
    Then the page title should contain "ShopKart"
    And the hero heading should be "Practise automation on a shop that behaves like a real one"

  Scenario Outline: Navigation links are visible
    Then the "<link>" link should be displayed

    Examples:
      | link           |
      | Home           |
      | My Orders      |
      | Practice Tasks |
      | Login          |

  Scenario: Navigate to login page
    When the user clicks the "Login" link
    Then the URL should contain "login.html"

  Scenario: Navigate to My Orders
    When the user clicks the "My Orders" link
    Then the URL should contain "orders.html"

  Scenario: Sort products
    When the user sorts products by "Price: low to high"
    Then at least one product should be displayed
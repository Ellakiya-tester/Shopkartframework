
 Feature: ShopKart Login Functionality


Scenario: Successful login with valid credentials
    Given user is on ShopKart login page
    When user enters username "qa.tester"
    And user enters password "Passw0rd"
    And user clicks on login button
    Then user should navigate to dashboard
Feature: Login functionality

  Scenario: To check login functionality with valid credentials
    Given User is on login page
    When user enters email as "admin@yourstore.com" and password as "admin"
    And Click on login button
    Then page title should be "Dashboard / nopCommerce administration"
    When user click on logout link
    Then page title should be "nopCommerce demo store. Login"
    And close browser
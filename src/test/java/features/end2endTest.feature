Feature: Search investment product

  Scenario: Search invenstment product in explore menu
    Given The user navigates to Bibit main page
    When Bibit main page is displayed
    And The user clicks Login button on the header
    And Login Page is displayed
    And The user input phone number
    And The user clicks Login button
    And Verification Page is displayed
    And The user input email verification code
    And The user input phone verification code
    And The user input PIN
    And The user clicks Lanjut button
    And Homepage is displayed
    And The user clicks Explore button
    And Explore page is displayed
    And The user searches Investment product
    And Product Details Page is Displayed
    And The user clicks back button on the Product Details Page
    And The user clicks back button on the Explore Page
    And The user clicks Profile Menu
    And Profile menu is displayed
    And The user clicks Log Out
    Then Log Out successful
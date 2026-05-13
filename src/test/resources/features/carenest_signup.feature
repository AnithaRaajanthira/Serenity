Feature: Carenest Signup

  Scenario: A new user signs up from the login page and lands on the Homepage
    Given Anitha opens the Carenest login page
    When she navigates to the Register page
    And she fills in her details and creates a new account
    Then she should land on the Homepage with a Welcome message
Feature: Login


  Scenario Outline: Test Login is successful
    Given I landed on Home Page
    When Logged in with username <user> and password <password>
    Then Login is successful for user <user>

    Examples:
      | user  		|  password|
      | Gopikrishna |  Gopi14kals|





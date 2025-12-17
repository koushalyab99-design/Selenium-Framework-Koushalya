@tag
Feature: Error validation
  
  Background:
  Given I landed on Ecommerce page



  @tag2
  Scenario Outline: Validating error message from Login page 
    Given Logged in with username <Username> and password <password>
    Then "Incorrect email or password." message is displayed
    

    Examples: 
      | Username               | password       | 
      | koushalyab99@gmail.com |  kous@2025    | 
      

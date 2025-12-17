@tag
Feature: Purchase the order from Ecommerce website
  
  Background:
  Given I landed on Ecommerce page



  @tag2
  Scenario Outline: Positive Test of submitting the order
    Given Logged in with username <Username> and password <password>
    When I add product <ProductName> to cart
    And Checkout <ProductName> and submit the order
    Then verify the "Thankyou for the order." message is displayed on Confirmation Page

    Examples: 
      | Username               | password       | ProductName   |
      | koushalyab99@gmail.com |  kousi@2025    | iphone 13 pro |
      

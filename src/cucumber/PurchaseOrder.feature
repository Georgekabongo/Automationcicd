Feature: Purchase the order from Ecommerce website
  I want to use this template for my feature file

  Background:
    Given I landed on Ecommerce Page

  @tag2
  Scenario Outline: Positive Test of Submitting the Order
    Given Logged in with username <name> and password <password>
    When I add product <productName> to cart
    And Checkout <productName> and submit the order
    Then "THANKYOU FOR THE ORDER." message is displayed on confirmationPage

    Examples:
      |name					|password				|productName	|
      |rahulshetty@gmail.com	|IamKing@000			|ZARA cOAT 3	|
      |kmfiston@gmail.com		|rahulshetty1Academy#	|IPHONE 13 PRO	|
	
	
	
	

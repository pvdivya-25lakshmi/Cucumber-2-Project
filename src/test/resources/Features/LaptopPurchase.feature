#Author: divya@your.domain.com

Feature: Laptop Purchase feature

Background:
 Given User launch the browser
    And Login to flipkart page

@laptop
  Scenario: Laptop Purchase Scenario
    
    When User search the product
    Then User handling the window

 Scenario: Laptop Purchase Scenario with one dim list
    
    When User search the product with list
    |ASUS Vivobook|
    |Dell|
    Then User handling the window
Feature: searchproduct

Scenario Outline: search fish

When click signinbutton
Given enter name "<uname>"
And password  
Then click login

Given user in homepage click search box and enter fish
When click search option
And select goldfish productid
And click item id 
And click add to cart
And select quantity and update cart
Then proceed checkout

Examples:
|uname|
|j2ee|






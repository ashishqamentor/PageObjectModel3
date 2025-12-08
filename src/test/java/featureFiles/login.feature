Feature: to verify login functionality.

Scenario Outline:toverify to verify login
Given user is on login page
When user enters <username> and <password>
And click on login button
Then Iventory page "https://www.saucedemo.com/inventory.html" should display.

Examples:
    | username					 | password        |
    | standard_user    			 | secret_sauce    |
    | locked_out_user    		 | secret_sauce    |
    | performance_glitch_user    | secret_sauce    |
    | error_user    			 | secret_sauce    |
    | visual_user    			 | secret_sauce    |
Feature: shopping vegitable

Scenario: End to end Checkout journey
Given user is on greenkart site
When user adds vegitable in basket
Then user performs checkout journey
And confirm message is displyed

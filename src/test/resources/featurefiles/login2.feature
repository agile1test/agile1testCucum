
Feature: Login Feature

Background:
Given user is in the login page

@smoke
Scenario: Valid login
When user inserts email and password
And user clicks on login
Then User should be logged in
And user should be navigated to the dashboard


Scenario Outline: inValid login
New Line added here
When user inserts invalid '<email>' and '<password>'
And user clicks on login
Then User should be logged in
And user should be navigated to the dashboard

Examples:
|email               |password     |
|john@doe.com        |1232435aaa |
|Secondjohn@doe.com  |dasdasweqwe|
|thirdjohn@doe.com  |dasdasweqwe|











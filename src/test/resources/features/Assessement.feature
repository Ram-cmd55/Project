Feature: End to End automation of The Internet application

    Background:
        Given User launches the browser
        And User opens the application "https://the-internet.herokuapp.com"

    Scenario: Verify page title
        Then User should see page title containing "The Internet"

    Scenario: Verify login functionality
        When User navigates to Form Authentication page
        And User logs in with username "tomsmith" and password "SuperSecretPassword!"
        Then User should see login success message

    Scenario: Dynamic loading
        When User navigates to Dynamic Loading page
        And User starts loading example
        Then User should see "Hello World!"

    Scenario: Dropdown selection
        When User navigates to Dropdown page
        And User selects option "2"
        Then Option "2" should be selected

    Scenario: Checkbox selection
        When User navigates to Checkboxes page
        Then All checkboxes should be selected

    Scenario: Multiple window handling
        When User handles multiple windows
        Then User should return to parent window

    Scenario: Iframe interaction
        When User enters "Hello iframe" in iframe
        Then Text should be entered successfully

    Scenario: JavaScript alert
        When User handles JavaScript alert
        Then Alert should be accepted

    Scenario: Data table validation
        When User checks due amount "$50.00"
        Then Amount should be present in table

    Scenario: Add/Remove elements
        When User adds elements
        Then Elements should be removed successfully
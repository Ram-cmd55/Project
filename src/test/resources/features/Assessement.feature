Feature: End to End Automation of The Internet Application

    Background:
        Given User launches browser
        And User opens application

    Scenario: Verify Page Title
        Then User should see correct page title

    Scenario: Verify Login Functionality
        When User navigates to login page
        And User enters valid credentials
        Then User should be logged in successfully

    Scenario: Verify Dynamic Loading
        When User navigates to dynamic loading page
        And User starts dynamic loading
        Then User should see dynamic loading text

    Scenario: Verify Dropdown Selection
        When User navigates to dropdown page
        And User selects dropdown option
        Then Dropdown option should be selected

    Scenario: Verify Checkboxes
        When User navigates to checkboxes page
        Then All checkboxes should be selected

    Scenario: Verify Multiple Window Handling
        When User handles multiple windows
        Then User should return to parent window

    Scenario: Verify Iframe Interaction
        When User enters text in iframe
        Then Text should be entered in iframe

    Scenario: Verify JavaScript Alert
        When User triggers JavaScript alert
        Then Alert should be accepted

    Scenario: Verify Data Table Content
        When User checks table data
        Then Required data should be present in table

    Scenario: Verify Add Remove Elements
        When User adds and removes elements
        Then Elements should be handled correctly
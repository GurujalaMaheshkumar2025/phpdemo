Feature: PHPTravel Application End to End Flow

Background:
Given User launches the browser
And User navigates to PHPTravel
When User logs in with email and password

Scenario: Visa Booking
When User selects visa service
Then User should be redirected to HomePage
And User closes current window

Scenario: Flight Booking
When User opens new window
And User navigates to PHPTravel
And User selects flights service
And User books a flight
Then User verifies dashboard is displayed
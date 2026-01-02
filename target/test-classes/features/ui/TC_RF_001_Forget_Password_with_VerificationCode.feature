Feature: Forgot password Functionality

Background:
Given User opens the application
When User navigates to signin page

@Regression @Smoke @ui @TC_RF_002
Scenario: Verify password recovery email is sent after forgot password 
	When User enters registered email id
	And User continues to next step
	And User clicks on forgot password link
	And User submits forgot password request
	Then User should receive a password recovery email at the registered email address
	And User verifies the email subject, email body, and sender address of the received email
	And User enters the verification code received in email
	And User submits the verification code 
	


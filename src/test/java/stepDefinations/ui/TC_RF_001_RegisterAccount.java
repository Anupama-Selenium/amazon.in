package stepDefinations.ui;

import utils.Constants;
import utils.EmailDetailsPojo;
import utils.ReadEmail;

import static org.testng.Assert.fail;

import org.testng.Assert;

import base.BaseTest;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TC_RF_001_RegisterAccount extends BaseTest {
//	Email verification
//	IMAP enabled or not for Email account [3rd party access the email] [protocols: IMAP, SMTP]: Gmail setting-> Forwarding and POP/IMAP->enable IMAP
//	2FA should be On: gmail-> manage your google account->security->enable 2FA authentication
//	gmail account->manage google account-> search "app password"-> create "App password"->copy and paste to constants
//	App password/ passcode required
//	use JavaMail API
//	Add dependency:1) jakarta.mail, 2) jakarta.activation
//	get code from chatgpt
	EmailDetailsPojo email;
	@Given("User opens the application")
	public void user_opens_the_application() {
		getLogger().info("Application is opening");
	}

	@When("User navigates to signin page")
	public void user_navigates_to_signin_page() {
//		var homePage = pageObjectManager.getHomePage();
		pageObjectManager.getHomePage().openSigninPage();
		getLogger().info("Navigating to signIn page");
	}
	@When("User enters registered email id")
	public void user_enters_registered_email_id() {
		pageObjectManager.getSignInPage().enterEmail(Constants.username);
	}

	@When("User continues to next step")
	public void user_continues_to_next_step() {
		pageObjectManager.getSignInPage().submitEmailId();
	}

	@When("User clicks on forgot password link")
	public void user_clicks_on_forgot_password_link() {
		pageObjectManager.getSignInPage().goToGorgetPasswordPage();
	}

	@When("User submits forgot password request")
	public void user_submits_forgot_password_request() {
		pageObjectManager.getSignInPage().submitForgetPassword();
	}

	@Then("User should receive a password recovery email at the registered email address")
	public void user_should_receive_a_password_recovery_email_at_the_registered_email_address() throws Exception  {
		Thread.sleep(6000);
		email = ReadEmail.readLatestMail();
		
		getSoftAssert().assertNotNull(email, "Email not received");
		System.out.println("Subject: "+email.getSubject());
		System.out.println("From: "+email.getFrom());
		System.out.println("Body: "+email.getBody());
	}

	@Then("User verifies the email subject, email body, and sender address of the received email")
	public void user_verifies_the_email_subject_email_body_and_sender_address_of_the_received_email() {
		getSoftAssert().assertEquals(email.getSubject(), Constants.emailSubject);
		getSoftAssert().assertEquals(email.getFrom(), Constants.emailSenderAddress);
	    
	}

	@Then("User enters the verification code received in email")
	public void user_enters_the_verification_code_received_in_email() {
		pageObjectManager.getSignInPage().enterSecurityCode(email.getPasscode());
	}

	@Then("User submits the verification code")
	public void user_submits_the_verification_code() {
		pageObjectManager.getSignInPage().submitSecurityCode();
	}
}



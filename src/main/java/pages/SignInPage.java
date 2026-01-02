package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.BasePage;
import utils.ReadEmail;

public class SignInPage extends BasePage{
	
	
	private By emailField = By.id("ap_email_login");
	private By continueButton = By.xpath("//input[contains(@type, 'submit')]");
	private By forgetPasswordLink = By.linkText("Forgot password?");
	private By emailFieldAtForgetPassword = By.id("ap_email");
	private By forgetPasswordContinueButton =By.xpath("//input[@id='continue']");
	private By securityCodeField = By.xpath("//input[contains(@class,'a-input-text')]");
	private By submitCodeButton = By.xpath("//input[contains(@aria-labelledby, 'cvf-submit-otp-button-announce')]");
	
	public SignInPage(WebDriver driver) {
		super(driver);
	}
	public void enterEmail(String email) {
		sendKeys(emailField, email);
	}
	public void submitEmailId() {
		click(continueButton);
	}
	public void goToGorgetPasswordPage()
	{
		driver.findElement(forgetPasswordLink).click();;
	}
	public void checkEmailIsPresentInField(String email)
	{
		sendKeys(emailFieldAtForgetPassword, email);
	}
	public void submitForgetPassword()
	{
		click(forgetPasswordContinueButton);
	}
	public void enterSecurityCode(String securityCode)
	{
		driver.findElement(securityCodeField).sendKeys(securityCode);
//		sendKeys(securityCodeField, securityCode);
	}
	public void submitSecurityCode()
	{
		click(submitCodeButton);
	}
	
	
}

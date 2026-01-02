package utils;
import org.openqa.selenium.WebDriver;

import pages.HomePage;
import pages.SignInPage;

public class PageObjectManager {
	private WebDriver driver;
	private HomePage homepage;
	private SignInPage signinpage;

	public PageObjectManager(WebDriver driver) 
	{
		this.driver = driver;
	}

	public HomePage getHomePage()
	{
		if(homepage==null)
		{
		homepage = new HomePage(driver);
		}
		return homepage;
	}
	
	public SignInPage getSignInPage()
	{
		if(signinpage==null)
		{
		signinpage = new SignInPage(driver);
		}
		return signinpage;
	}
	

}

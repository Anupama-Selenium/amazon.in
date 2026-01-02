package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.BasePage;

public class HomePage extends BasePage{
	private By signIn = By.xpath("//span[text()='Hello, sign in']");
	
	public HomePage(WebDriver driver)
	{
		super(driver);
	}
	 
	public void openSigninPage()
	{
//		driver.findElement(myAccountMenu).click();
		click(signIn);
	}
	

	
}

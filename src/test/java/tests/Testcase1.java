//package tests;
//import org.testng.Assert;
//import org.testng.annotations.DataProvider;
//import org.testng.annotations.Test;
//import base.BaseTest;
//public class Testcase1 extends BaseTest {
//	
//	String email = "adminuser"; 
//	String password = "12345";
//	
//	@Test(dataProvider = "getData")
//	public void enteringCredentials(String email, String password)
//	{
////new changes as comment to check jenkins get trigger automatically via //webhook or not
//		getLogger().info("Signin into LoginPage");
//		pageObjectManager.getHomePageEvents().clickOnSignIn();
//		getLogger().info("verify If Login Page Is Loaded");
//		pageObjectManager.getLoginPageEvents().login(email, password);;
//		Assert.fail("Intentional failure to capture screenshot");
//	}
//	
//	@DataProvider
//	public Object[][] getData()
//	{
//		return new Object[][] {{"adminuser", "12345"}, {"abcdefgh", "98765"}};
//	}
//
//}

package tests;
import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;

public class Testcase2 extends BaseTest{
	

    @Test
    public void verifyScreenshotFunctionality()
    {
//    	getLogger().info("verifyScreenshotFunctionality method started");
    	System.out.println("testing Screenshot capture");
    	Assert.fail("Intentional failure to capture screenshot");
    }
   

}

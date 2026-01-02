package stepDefinations;

import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.ExtentTest;
//import io.cucumber.java.Scenario;
import utils.PageObjectManager;
import base.BaseTest;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import com.aventstack.extentreports.Status;

public class Hooks extends BaseTest {

	@Before()
	public void beforeScenario(Scenario scenario) throws Exception {
		initReports();
		if (getDriver() == null) {
			setupDriver("chrome", "local"); // You can parameterize browser/runOn if needed
			getDriver().manage().window().maximize();
			getDriver().get(utils.Constants.url);
			getDriver().manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(20));
		}
		ExtentTest test = extent.createTest(scenario.getName());
		logger.set(test);

		// Initialize PageObjectManager here
		pageObjectManager = new PageObjectManager(getDriver());
		System.out.println(">>> HOOKS EXECUTED <<<");
	}

	@After
	public void afterScenario(Scenario scenario) {
		ExtentTest test = getLogger(); // get ThreadLocal ExtentTest
		try {
			getSoftAssert().assertAll();
			test.log(Status.PASS, scenario.getName() + " - PASSED");
		} catch (AssertionError e) {
			test.log(Status.FAIL, scenario.getName() + " - FAILED");
			test.fail(e); // ✅ THIS logs assertion message in Extent
			throw e;
		}
		if (test != null) {
			if (scenario.isFailed()) {
//            	Throwable error = scenario.getError();
				test.log(Status.FAIL, scenario.getName() + " - FAILED");

//                if(error !=null)
//                {
//                	test.fail(error);
//                }
				try {
					// Take screenshot and attach
					String screenshotPath = getScreenshot(scenario.getName(), getDriver());
					if (screenshotPath != null) {
						test.addScreenCaptureFromPath(screenshotPath);
						SoftAssert softAssert = new SoftAssert();
						softAssert.assertAll();
					}
				} catch (Exception ex) {
					ex.printStackTrace();
				}

			} else {
				test.log(Status.PASS, scenario.getName() + " - PASSED");
			}
		}

		quitDriver();
		extent.flush();
	}
}
//		@Before("@DeletePlace")
//		public void beforeScenario() throws IOException
//		{
//			ExtentTest test = extent.createTest(scenario.getName());
//	        logger.set(test);
//			placeValidationStepdef placesdf = new placeValidationStepdef();
//			if(placeValidationStepdef.placeId==null)
//			{
//			placesdf.add_place_payload(100, "rush", "(+91) 1234567890 ", "10, dhule, maharastra ", "http://google.com", "german");
//			placesdf.user_calls_with_http_request("AddPlaceAPI", "post");
//			placesdf.verify_the_place_id_created_maps_to_using("rush", "GetPlaceAPI");
//		}

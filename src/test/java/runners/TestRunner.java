package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features="src/test/resources/features/ui", 
				 glue= {"stepDefinations", 
						 "stepDefinations.ui"},
				 plugin = {"pretty"}
				)
public class TestRunner extends AbstractTestNGCucumberTests{

}

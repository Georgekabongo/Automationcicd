package cucumber;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features="src/test/java/cucumber", glue= {"StepDefinition"}, monochrome=true, plugin= {"html:taget-output/cucumber-reports.html"})

public class TestngTestRunner extends AbstractTestNGCucumberTests {
	

}

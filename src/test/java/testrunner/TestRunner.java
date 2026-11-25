
package testrunner;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
	    features = "src/test/resources/Features",   // same spelling and case as the folder
	    glue = {"steps", "Baseclass"},
	    plugin = {"pretty", "html:target/cucumber-reports.html"},
	    monochrome = true
	)

public class TestRunner extends AbstractTestNGCucumberTests {

    
	@Override
	@DataProvider(parallel = false)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}

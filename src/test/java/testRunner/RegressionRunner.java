package testRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
		features = "C:\\Users\\zahid\\workspaces\\August2025\\agile1testCucum\\src\\test\\resources\\featurefiles",
		glue = {"stepDefs"},
		plugin = {"pretty","html:target/regression.html","json:jsonReport/report.json"},
		tags ="@smoke"
		
		
		)


public class RegressionRunner extends AbstractTestNGCucumberTests {

}

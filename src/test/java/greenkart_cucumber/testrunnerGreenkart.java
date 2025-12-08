package greenkart_cucumber;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
features = 	"src/test/java/featureFiles/greenkart.feature" ,
glue = "greenkart_cucumber",
plugin = { "pretty","html:Report/Cucumber/greenkart.html" ,
					"json:Report/Cucumber/greenkartjson.json" },
monochrome = true	)

public class testrunnerGreenkart extends AbstractTestNGCucumberTests
{

}

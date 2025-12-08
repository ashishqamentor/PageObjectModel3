package login_cucumber;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "src/test/java/featureFiles/login.feature",
		glue = "login_cucumber",
		plugin = { "pretty" ,"html:Report/Cucumber/login.html",
							 "json:Report/Cucumber/login.json" },
		monochrome = true	
		
		)

public class logintestrunner  extends AbstractTestNGCucumberTests
{

}

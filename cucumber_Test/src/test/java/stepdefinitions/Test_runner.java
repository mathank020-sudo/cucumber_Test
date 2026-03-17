package stepdefinitions;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions (
		features="/cucumber_Test/src/test/resources/features",
		glue="stepdefinitions",
		plugin= {"pretty","html:/cucumber_Test/target/cucumber-report.html"},
		monochrome = true,
		tags = "@smoke"
		
		)

public class Test_runner {

}

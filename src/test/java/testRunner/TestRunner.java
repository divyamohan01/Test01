package testRunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "src/test/resources/Features/registration.feature"
// "@target/rerun.txt"
		, glue = { "stepDefinitions", "hooks" }, plugin = { "pretty", "html:target/cucumber-report.html",
				"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
				"rerun:target/rerun.txt" }, monochrome = true, dryRun = false, tags = "@sanity")
public class TestRunner {

	/*
	 * features -- define path of the feature file glue -- define path of the
	 * stepdefinition plugin -- define the report format -- pretty -- prints rep+ort
	 * in console, html:target/cucumber-report.html, json:target/cucumber.json,
	 * 
	 * junit:target/ monochrome -- avoid special characterrs in console dryRun --
	 * false -- run all the steps, if true -- only run the step definition, check
	 * only whether its exist or not publish -- true -- publish reports in cucumber
	 * server, link will be given in console, which will be exist in 24 hrs.. used
	 * for sharing reports to leads
	 */
}

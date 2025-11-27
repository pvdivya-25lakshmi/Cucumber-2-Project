package com.laptopPurchase;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "src//test//resources/Features",
					 glue = "com.laptopPurchase",
				   plugin = "html:target/Report-Cucumber.html",
			   monochrome = true,
			       dryRun = false,
			       tags = "@laptop")

public class TestRunnerClass {
	
	

}

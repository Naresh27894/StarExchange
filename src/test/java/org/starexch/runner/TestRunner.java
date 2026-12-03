package org.starexch.runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "src\\test\\resources\\feature",
dryRun = true , glue = "org.starexch_stepdefinition" )

public class TestRunner {
 
	 

	
	
} 
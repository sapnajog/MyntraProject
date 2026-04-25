package com.myntra.home_menu_runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
	    features = "src/test/resources/Features/ProductFiterPage.feature",
	    glue = "com.myntra.stepdefinitions",
	    plugin = {"pretty", "html:target/cucumber-report.html"}
	)
public class ProductFilterPageRunner extends AbstractTestNGCucumberTests {

}

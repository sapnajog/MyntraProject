package com.myntra.home_menu_runner;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/Features/ProductDetailsPage.feature",
    glue = {"com.myntra.stepdefinitions"},
    plugin = {
        "pretty",
        "html:target/cucumber-reports.html",
        "json:target/cucumber.json"
    }
    /*monochrome = true,
    tags = "@smoke or @regression"*/
)
public class ProductDetailsPageRunner extends AbstractTestNGCucumberTests {
}

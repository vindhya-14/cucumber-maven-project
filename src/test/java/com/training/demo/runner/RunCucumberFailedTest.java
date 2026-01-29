package com.training.demo.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "@target/rerun.txt",
    glue = {"com.training.demo.steps", "com.training.demo.hooks"},
    plugin = {
        "pretty",
        "html:target/cucumber-rerun-report.html"
    },
    monochrome = true
)
public class RunCucumberFailedTest extends AbstractTestNGCucumberTests {
}

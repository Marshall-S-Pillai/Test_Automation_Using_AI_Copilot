package com.saucedemo.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

/**
 * TestNG Cucumber Runner.
 * 
 * Run options:
 * - From Eclipse: Right-click this class → Run As → TestNG Test
 * - From Maven: mvn clean test
 * - Specific browser: mvn clean test -Dbrowser=edge
 * - Specific tags: Use Cucumber tags in @CucumberOptions or -Dcucumber.filter.tags="@Smoke"
 */
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.saucedemo.stepdefinitions"},
        plugin = {
                "pretty",
                "html:target/cucumber-reports/cucumber-html-report.html",
                "json:target/cucumber-reports/cucumber.json",
                "junit:target/cucumber-reports/cucumber.xml"
        },
        monochrome = true,
        dryRun = false,
        tags = "@Login"   // Run all login scenarios. Change to @Smoke or @ValidLogin as needed
)
public class TestRunner extends AbstractTestNGCucumberTests {
    // No code needed - AbstractTestNGCucumberTests handles execution
}

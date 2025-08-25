package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

/**
 * TestRunner class for executing BDD Cucumber tests
 * Author: Subramanya Thottimane Nagaprasad
 * Student ID: 2416094
 * Runs all SCRUM scenarios (SCRUM-10 to SCRUM-14) for Student Registration Form validations
 * Generates comprehensive cucumber reports for grading
 */
@CucumberOptions(
    features = "src/test/resources/features",
    glue = {"stepdefs", "hooks"},
    plugin = {
        "pretty",
        "html:target/cucumber-html-reports",
    },
    monochrome = true,
    publish = true,
    tags = "@SCRUM-10 or @SCRUM-11 or @SCRUM-12 or @SCRUM-13 or @SCRUM-14 or @SCRUM-15"
)
public class TestRunner extends AbstractTestNGCucumberTests {}

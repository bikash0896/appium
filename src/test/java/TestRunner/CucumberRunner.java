package TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(tags="", 
features= {"src/test/resources/FeatureFiles"},
glue= {"StepDefsFiles"},
plugin= {"pretty", "html:target/htmlreport.html"})
public class CucumberRunner extends AbstractTestNGCucumberTests
{
}
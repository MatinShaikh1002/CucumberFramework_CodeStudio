package TestRunner;

import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;

//@RunWith(Cucumber.class)
@CucumberOptions(
        features = ".\\Features\\LoginFeature.feature",
        glue = "StepDefinition",
        dryRun = false,
        monochrome = true,
        tags = "@Sanity",
        plugin = {"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"}
)
public class Run extends AbstractTestNGCucumberTests{
    // This class remains empty. It is used only as a runner with the above annotations.
}

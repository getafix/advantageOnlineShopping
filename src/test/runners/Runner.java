import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import org.junit.runner.RunWith;


@RunWith(Cucumber.class)
@CucumberOptions(features="src/test/java/resources/features",glue="stepDefinitions",
monochrome=true, dryRun = false, tags = "@tagname", plugin= {"html:target/cucumber.html"})
public class Runner  {

	
}






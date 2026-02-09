package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		
		features="C:\\Users\\Asus\\eclipse-workspace\\Test\\src\\test\\java\\Feature\\Bsearchfish.feature",
	//	features="C:\\Users\\Asus\\eclipse-workspace\\Test\\src\\test\\java\\Feature\\Ccheckout.feature",
		glue= {"StepDefinition","Hooks"},
		plugin= {"pretty","html:target/cucumber-report.html",}
		
		
		
		)

public class Runner extends AbstractTestNGCucumberTests{

}

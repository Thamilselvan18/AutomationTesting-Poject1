package Hooks;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeStep;

public class Hooks {
	  public static WebDriver driver;
	  

	    @Before
	    public void setup() {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	       driver.get("https://petstore.octoperf.com/actions/Catalog.action");
	      
	    }
	    
	    @BeforeStep
	    public void waitfor() throws InterruptedException {
	    	Thread.sleep(2000);
	    }

	/*    @After
	    public void teardown() {
	        if (driver != null) {
	            driver.quit();
	        }
	    }*/
}

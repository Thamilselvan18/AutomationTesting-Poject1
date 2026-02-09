package Zpfm; //2
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

public class PageTest {


	    WebDriver driver;
	    Page petStore;

	    @BeforeClass
	    public void setup() {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://petstore.octoperf.com/actions/Catalog.action");
	        petStore = new Page(driver);
	    }

	    @BeforeMethod
	    public void beforeMethod(Method method) throws InterruptedException {
	        System.out.println("Starting Test: " + method.getName());
	        Thread.sleep(2000);
	    }

	    @AfterMethod
	    public void afterMethod() throws IOException  {
	        
	    	TakesScreenshot ob =(TakesScreenshot)driver;
			File Source = ob.getScreenshotAs(OutputType.FILE);
			File destination = new File("D:\\opScrecnshot\\artoftesting.png");
			FileUtils.copyFile(Source, destination);
	        }
	    

		
		  @AfterClass public void teardown() 
		  { 
			  if (driver != null)
				  driver.quit(); 
			  }
		 

	    // -------- TESTS --------

	    @Test(priority = 1)
	    public void loginTest() throws InterruptedException {
	        petStore.login("j2ee", "j2ee");
	    }

	    @Test(priority = 2, dependsOnMethods = "loginTest")
	    public void searchAndSelectTest() {
	        petStore.searchAndSelectFish();
	    }

	    @Test(priority = 3, dependsOnMethods = "searchAndSelectTest")
	    public void updateCartTest() {
	      //  petStore.updateCart(2);
	        //petStore.proceedToCheckout();
	    	petStore.updateCart();
	    }
	    
	    @Test(priority = 4, dependsOnMethods = "updateCartTest")
	    public void checkoutTest() {
	    	petStore.proceedToCheckout();
	    }

	    @Test(priority = 5, dependsOnMethods = "updateCartTest")
	    public void paymentAndBillingTest() {
	        petStore.fillPaymentAndBilling();
	    }
	}

	
	
	

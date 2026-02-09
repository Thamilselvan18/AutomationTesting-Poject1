package Testng;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class loginTest {

	 WebDriver driver;
	    login log;

	    @Test
	    public void setUp() {
	       
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://petstore.octoperf.com/actions/Catalog.action"); // Replace with your site URL
             log = new login(driver);
             
             log.clickonsignin();
             log.enterUsername("j2ee");
             log.enterPassword("j2ee");
             log.clickLogin();
             
             log.clickandenter("fish");
             log.cS();
             
             log.prid();
             log.iidangel();
             
             
             
             
             
             
             
             
}
	    
	 
}

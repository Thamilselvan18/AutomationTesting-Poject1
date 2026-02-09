package Zpfm;            //  confirm and success  // An XML file in TestNG is a configuration file

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;



public class Testng2 {

	WebDriver driver;
    WebDriverWait wait;
    
    @BeforeSuite
    public void beforesuite() {
    	System.out.println("TEST SUITE 1");
    }

    @Parameters("browser")
    @BeforeClass
    public void setup(String browser) {
    	if(browser.equalsIgnoreCase("chrome"))
    	{
    		  driver = new ChromeDriver();
    	}
    	else if(browser.equalsIgnoreCase("edge"))
    	{
    		driver = new EdgeDriver();
    	}
    	else {
    		System.out.println("driver not found");
    	}
    	
      
        driver.manage().window().maximize();
        driver.get("https://petstore.octoperf.com/actions/Catalog.action");
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ---------------- LOGIN FLOW ---------------------

    @Test(priority = 1)
    public void signin() {
        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Sign In"))).click();
    }

    @Test(priority = 2, dependsOnMethods = "signin")
    public void enter_name() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username"))).sendKeys("j2ee");
    }

    @Test(priority = 3, dependsOnMethods = "enter_name")
    public void password() {
        WebElement pwd = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password")));
        pwd.clear();
        pwd.sendKeys("j2ee");
    }

    @Test(priority = 4, dependsOnMethods = "password")
    public void click_login() throws InterruptedException {
        wait.until(ExpectedConditions.elementToBeClickable(By.name("signon"))).click();

        try {
            Alert al = driver.switchTo().alert();
            Thread.sleep(1500);
            al.accept();
        } catch (NoAlertPresentException e) {
            System.out.println("No alert present");
        }
    }

    // ---------------- SEARCH FISH ---------------------

    @Test(priority = 5, dependsOnMethods = "click_login")
    public void user_in_homepage_click_search_box_and_enter_fish() {
        WebElement search = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//input[@type='text']")));
        search.click();
        search.sendKeys("fish");
    }

    @Test(priority = 6, dependsOnMethods = "user_in_homepage_click_search_box_and_enter_fish")
    public void click_search() {
        wait.until(ExpectedConditions.elementToBeClickable(By.name("searchProducts"))).click();
    }

    @Test(priority = 7, dependsOnMethods = "click_search")
    public void select_goldfish_productid() {
    	wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@id='Content']/div[2]/table/tbody/tr[2]/td[2]/b/a"))).click();
    }

    @Test(priority = 8, dependsOnMethods = "select_goldfish_productid")
    public void click_item_id() {
        WebElement item = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@id='Catalog']/table/tbody/tr[2]/td[1]")));
        item.click();
    }

    @Test(priority = 9, dependsOnMethods = "click_item_id")
    public void addtocart() {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@id='Content']/div[2]/table/tbody/tr[7]/td/a"))).click();
    }
    
    
    @Test(dependsOnMethods = {"addtocart"})
    public void select_quantity_and_update_cart() {
    	
    	
    	 WebElement quantityInput = wait.until(ExpectedConditions.elementToBeClickable(
    	            By.xpath("//div[@id=\"Catalog\"]/child::div[1]/form/table/tbody/tr[2]/td[5]/input")));
    	    
    	    quantityInput.clear(); // clear existing quantity
    	    quantityInput.sendKeys("5"); // set new quantity

    	    // Wait for Update button to be clickable and click it
    	    WebElement updateBtn = wait.until(ExpectedConditions.elementToBeClickable(
    	            By.xpath("//div[@id=\"Catalog\"]/child::div[1]/form/table/tbody/tr[3]/td/input")));
    	    updateBtn.click();
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
   /* 	WebElement q =driver.findElement(By.xpath("//div[@id=\"Catalog\"]/child::div[1]/form/table/tbody/tr[2]/td[5]/input"));
    	q.click();
    	q.clear();
    	q.sendKeys("5");
    	
    	driver.findElement(By.xpath("//div[@id=\"Catalog\"]/child::div[1]/form/table/tbody/tr[3]/td/input")).click();
    	*/
    //	driver.findElement(By.linkText("Proceed to Checkout")).click();
      //  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		/*
		 * try { // Locate the quantity input using a stable attribute By
		 * quantityLocator = By.xpath("//div[@id='Cart']//input[@name='quantity']");
		 * WebElement quantityInput =
		 * wait.until(ExpectedConditions.elementToBeClickable(quantityLocator));
		 * 
		 * // Scroll into view in case element is off-screen ((JavascriptExecutor)
		 * driver).executeScript("arguments[0].scrollIntoView(true);", quantityInput);
		 * 
		 * // Clear and set new quantity quantityInput.clear();
		 * quantityInput.sendKeys("2"); // change as needed
		 * 
		 * // Click the Update button By updateBtnLocator =
		 * By.xpath("//div[@id='Cart']//input[@value='Update']"); WebElement updateBtn =
		 * wait.until(ExpectedConditions.elementToBeClickable(updateBtnLocator));
		 * updateBtn.click();
		 * 
		 * } catch (Exception e) { e.printStackTrace(); // optionally fail the test
		 * explicitly assert false : "Failed to update quantity in cart"; }
		 */
    }

    @Test(dependsOnMethods = {"select_quantity_and_update_cart"})
    public void proceed_checkout() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        By proceedBtnLocator = By.xpath("//a[text()='Proceed to Checkout']");
        WebElement proceedBtn = wait.until(ExpectedConditions.elementToBeClickable(proceedBtnLocator));
        proceedBtn.click();
    }

    @Test(dependsOnMethods = {"proceed_checkout"})
    public void fill_payment_and_billing_info_and_place_order() throws InterruptedException {

        // Select credit card type
        WebElement cardTypeSelect = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//select[@name='order.cardType']")));
        Select cardType = new Select(cardTypeSelect);
        cardType.selectByIndex(1);  // change index as needed

        // Enter expire date
        WebElement expiry = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//input[@name='order.expiryDate']")));
        expiry.clear();
        expiry.sendKeys("06/25");

        // Billing first name
        WebElement firstName = wait.until(ExpectedConditions.elementToBeClickable(
                By.name("order.billToFirstName")));
        firstName.clear();
        firstName.sendKeys("Ram");

        // Billing last name
        WebElement lastName = wait.until(ExpectedConditions.elementToBeClickable(
                By.name("order.billToLastName")));
        lastName.clear();
        lastName.sendKeys("R");

        // Billing address 1
        WebElement address1 = wait.until(ExpectedConditions.elementToBeClickable(
                By.name("order.billAddress1")));
        address1.clear();
        address1.sendKeys("add12,1street");

        // Billing address 2
        WebElement address2 = wait.until(ExpectedConditions.elementToBeClickable(
                By.name("order.billAddress2")));
        address2.clear();
        address2.sendKeys("street2,city2");

        // City
        WebElement city = wait.until(ExpectedConditions.elementToBeClickable(
                By.name("order.billCity")));
        city.clear();
        city.sendKeys("kovai");

        // State
        WebElement state = wait.until(ExpectedConditions.elementToBeClickable(
                By.name("order.billState")));
        state.clear();
        state.sendKeys("TN");

        // Zip
        WebElement zip = wait.until(ExpectedConditions.elementToBeClickable(
                By.name("order.billZip")));
        zip.clear();
        zip.sendKeys("641001"); // replace masked value

        // Country
        WebElement country = wait.until(ExpectedConditions.elementToBeClickable(
                By.name("order.billCountry")));
        country.clear();
        country.sendKeys("India");

        // Click Continue
        WebElement continueBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//input[@value='Continue']")));
        continueBtn.click();
        Thread.sleep(2000);

        // Confirm order
        WebElement confirmOrderLink = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[@href='/actions/Order.action?newOrder=&confirmed=true']")));
        confirmOrderLink.click();
    }
    
    @BeforeMethod
    public void beforemethod() throws InterruptedException {
    	System.out.println("Started ");
    
    	 
    }

    @AfterMethod
    public void aftermethod() throws IOException {
   	 System.out.println(" Ended");
   	 
		
   	TakesScreenshot ob =(TakesScreenshot)driver;
	File Source = ob.getScreenshotAs(OutputType.FILE);
	File destination = new File("C:\\Users\\Asus\\eclipse-workspace\\Test\\screenshots\\jpet.png");
	FileUtils.copyFile(Source, destination);
		 
	
    }
    
    @BeforeTest
   public void beforetest() {
	   System.out.println("TEST proceded");
   }

   @AfterTest
  public void Aftertest()  {
	   
	   System.out.println("TEST SUCCESS");
	   
	   
   }
   @AfterClass
   public void closesetup() {
	   driver.quit();
   }
   
   @AfterSuite
   public void aftersuite() {
	   System.out.println("ALL THE TEST PASSED");
   }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    

	/*
	 * @Test(priority = 10, dependsOnMethods = "addtocart") public void
	 * select_quantity_and_update_cart() {
	 * 
	 * WebElement quantity =
	 * wait.until(ExpectedConditions.visibilityOfElementLocated(
	 * By.xpath("//div[@id='Cart']/form/table/tbody/tr[2]/td[5]//input")));
	 * 
	 * quantity.click(); quantity.clear(); quantity.sendKeys("3");
	 * 
	 * wait.until(ExpectedConditions.elementToBeClickable(
	 * By.xpath("//input[@value='Update Cart']"))).click(); }
	 * 
	 * @Test(priority = 11, dependsOnMethods = "select_quantity_and_update_cart")
	 * public void proceed_checkout() {
	 * 
	 * WebElement checkout =
	 * wait.until(ExpectedConditions.visibilityOfElementLocated(
	 * By.xpath("//a[text()='Proceed to Checkout']"))); checkout.click(); }
	 */

	/*
	 * @AfterClass public void tearDown() { driver.quit(); }
	 */

}

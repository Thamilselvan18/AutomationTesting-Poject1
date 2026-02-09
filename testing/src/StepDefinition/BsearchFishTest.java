package StepDefinition;

import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.function.Function;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import Hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class BsearchFishTest {
	WebDriver driver = Hooks.driver;

	
	  void open() {
	  driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.get("https://petstore.octoperf.com/actions/Catalog.action");
	  
	  }
	 
	

	// login
	@When("click signinbutton")
	public void signin() {
		driver.findElement(By.linkText("Sign In")).click();
	}

	@Given("enter name {string}")
	public void enter_name(String name) {
		driver.findElement(By.name("username")).sendKeys(name);
	}

	@Given("password")
	public void password() {
		WebElement pwd = driver.findElement(By.name("password"));
		pwd.clear();
		pwd.sendKeys("j2ee");
	}

	@Then("click login")
	public void click_login() {
		driver.findElement(By.name("signon")).click();
		

		try {
			Alert al = driver.switchTo().alert();
		
			al.accept();
		} catch (NoAlertPresentException e) {
			System.out.println("No alert present");
		}

	}

//fish
	@Given("user in homepage click search box and enter fish")
	public void user_in_homepage_click_search_box_and_enter_fish() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement search = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@type=\"text\"]")));

		search.click();

		search.sendKeys("fish");
	}

	@When("click search option")
	public void click_search() {
		driver.findElement(By.name("searchProducts")).click();

	}

	@When("select goldfish productid")
	public void select_goldfish_productid() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.findElement(By.xpath("//div[@id=\"Content\"]/child::div[2]/table/tbody/tr[2]/td[2]/b/a")).click();
	}

	@When("click item id")
	public void click_item_id() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement element = wait.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//div[@id=\"Catalog\"]/table/tbody/tr[2]/td[1]")));
		element.click();

		// driver.findElement(By.xpath("//a[text()=\"EST-20\"]")).click();

	}

	@When("click add to cart")
	public void addtocart() {
		// driver.findElement(By.xpath("//div[@id=\"Content\"]/child::div[2]/table/tbody/tr[7]/td/a")).click();

		driver.findElement(By.linkText("Add to Cart")).click();
	}

	
	  @When("select quantity and update cart") 
	  public void select_quantity_and_update_cart() {
		 WebElement select= driver.findElement(By.name("EST-20"));
		
		 select.click();
		 select.clear();
		 select.sendKeys("2");
	  }
	 /* 
	  Wait<WebDriver>wait = new
	  FluentWait<>(driver).withTimeout(Duration.ofSeconds(20))
	  .pollingEvery(Duration.ofSeconds(5)); WebElement quantity =
	  wait.until(ExpectedConditions.elementToBeClickable(driver.findElement
	  (By.xpath("//div[@id=\"Cart\"]/child::form/table/tbody/tr[2]/td[5]/input"))))
	  ; // By.xpath(
	  "//div[@id='Cart']/form/table/tbody/tr[2]/td[5]//input[@type='text']")));
	  
	  
	  quantity.click(); quantity.clear();
	  */
	 // quantity.sendKeys("3");
	  
	  // driver.findElement(By.  xpath("//div[@id=\"Cart\"]/form/table/tbody/tr[3]/td[1]//input[@value=\"Update Cart\"]"
	 // )).click(); driver.findElement(By.linkText("Proceed to Checkout")).click(); }//
	 

	
	  @Then("proceed checkout") public void proceed_checkout() { 
	  driver.findElement(By.linkText("Proceed to Checkout")).click();
	  //driver.findElement(By.xpath("//a[@class=\"Button\"]/parent::div")).click();
	 // driver.findElement(By.xpath("//a[text()=\"Proceed to Checkout\"]")).click();
	  }
	 
// cart

}

package Zpfm;  // Succesfull run

import java.time.Duration;


import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Testng {

	WebDriver driver;

	// -------------------- SETUP ------------------------
	@BeforeClass
	public void open() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://petstore.octoperf.com/actions/Catalog.action");
	}

	// -------------------- LOGIN ------------------------

	@Test(priority = 1)
	public void signin() {
		driver.findElement(By.linkText("Sign In")).click();
	}

	@Test(priority = 2)
	public void enter_name() {
		driver.findElement(By.name("username")).sendKeys("j2ee");
	}

	@Test(priority = 3)
	public void password() {
		WebElement pwd = driver.findElement(By.name("password"));
		pwd.clear();
		pwd.sendKeys("j2ee");
	}

	@Test(priority = 4)
	public void click_login() throws InterruptedException {

		driver.findElement(By.name("signon")).click();

		try {
			Alert al = driver.switchTo().alert();
			Thread.sleep(2000);
			al.accept();
		} catch (NoAlertPresentException e) {
			System.out.println("No alert present");
		}
	}

	// -------------------- FISH SEARCH ------------------------

	@Test(priority = 5)
	public void user_in_homepage_click_search_box_and_enter_fish() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement search = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//input[@type='text']")));

		search.click();
		search.sendKeys("fish");
	}

	@Test(priority = 6)
	public void click_search() {
		driver.findElement(By.name("searchProducts")).click();
	}

	@Test(priority = 7)
	public void select_goldfish_productid() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.findElement(By.xpath("//div[@id='Content']/child::div[2]/table/tbody/tr[2]/td[2]/b/a")).click();
	}

	@Test(priority = 8)
	public void click_item_id() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement element = wait.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='Catalog']/table/tbody/tr[2]/td[1]"))
		);
		element.click();
	}

	@Test(priority = 9)
	public void addtocart() {
		driver.findElement(By.xpath("//div[@id='Content']/child::div[2]/table/tbody/tr[7]/td/a")).click();
	}

	@Test(priority = 10)
	public void select_quantity_and_update_cart() {

		WebElement quantity = driver.findElement(By
				.xpath("//div[@id='Cart']/form/table/tbody/tr[2]/td[5]//input[@type='text']"));

		quantity.click();
		quantity.clear();
		quantity.sendKeys("3");

		driver.findElement(By.xpath("//div[@id='Cart']/form/table/tbody/tr[3]/td[1]//input[@value='Update Cart']"))
				.click();
	}

	@Test(priority = 11)
	public void proceed_checkout() {
		driver.findElement(By.xpath("//a[text()='Proceed to Checkout']")).click();
	}

	// -------------------- CLEANUP ------------------------
	@AfterClass
	public void tearDown() {
		driver.quit();
	}
	
	@BeforeMethod
	public void Beforemethod() throws InterruptedException {
		Thread.sleep(2000);
	}


}

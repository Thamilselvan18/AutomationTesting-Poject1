package StepDefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import Hooks.Hooks;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Ccheckout {
	WebDriver driver = Hooks.driver;

	@When("update quantity")
	public void update_quantity() {
		 WebElement select= driver.findElement(By.name("EST-20"));
			
		 select.click();
		 select.clear();
		 select.sendKeys("2");
	}

	@When("click update")
	public void click_update() {

		   driver.findElement(By.xpath
				   ("//div[@id=\"Cart\"]/form/table/tbody/tr[3]/td[1]//input[@value=\"Update Cart\"]")).click();
	}

	@When("click proced")
	public void click_proced() {
		 driver.findElement(By.linkText("Proceed to Checkout")).click();
	}
	@When("enter uname")
	public void enter_uname() {
		driver.findElement(By.name("username")).sendKeys("j2ee");
	}

	@Then("click submit")
	public void click_submit() {
		driver.findElement(By.name("signon")).click();
	}

}

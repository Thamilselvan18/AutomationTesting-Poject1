/*package StepDefinition;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


import org.openqa.selenium.By;

public class Asignin {
	WebDriver driver;
	
	
	@When("click signin")
	public void click_signin() {
		
		driver.findElement(By.xpath("//a[text()=\"Sign In\"]")).click();
	    
	
	}

	@Given("enter name {string}")
	public void enter_name(String string1) {
		driver.findElement(By.name("username")).sendKeys(string1);
	    
	}

	@Given("enter your passwords {string}")
	public void enter_your_passwords(String string) {
	
		driver.findElement(By.name("password")).clear();
	    
		driver.findElement(By.name("password")).sendKeys(string);
	    
	}
	   

	@Then("click login option")
	public void click_login_option() {
	    driver.findElement(By.name("signon")).click();
	}
}
*/
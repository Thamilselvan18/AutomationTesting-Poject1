package Testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class login {
	 WebDriver driver;
	 
	 @FindBy(linkText="Sign In")
	 WebElement clickSignin;
	 
	 @FindBy(name="username")
	  WebElement usernameField;

	    @FindBy(name="password")
	    WebElement passwordField;

	    @FindBy(name="signon")
	    WebElement loginButton;
	    
	 @FindBy(name="keyword")
	 WebElement clicksearchbox;
	 
	 @FindBy(name="searchProducts")
	 WebElement clicksearch;
	 
	 @FindBy(xpath="//font[normalize-space()='FI-SW-01']")
	 WebElement clickAngel;
	 
	 @FindBy(xpath ="//div[@id=\"Catalog\"]/table/tbody/tr[2]/td[5]")
	 WebElement clickitemid;
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 

	public login(WebDriver driver) {
		  this.driver = driver;
	        PageFactory.initElements(driver, this); // Initialize web elements
	    }
	
	
	public void clickonsignin() {
		clickSignin.click();
	}
	 public void enterUsername(String username) {
		 usernameField.click();
	        usernameField.sendKeys(username);
	    }

	    public void enterPassword(String password) {
	    	passwordField.click();
	    	passwordField.clear();
	        passwordField.sendKeys(password);
	    }

	    public void clickLogin() {
	        loginButton.click();
	    }
	    
	    
	    public void clickandenter(String name) {
	    clicksearchbox.click();
	    clicksearchbox.sendKeys(name);
	    }
	    
	    public void cS() {
	    	 clicksearch.click();
	    }
	    
	    public void prid() {
	    	clickAngel.click();
	    }
	    
	    
	    public void iidangel() {
	    	clickitemid.click();
	    }
	    
	    
	    
	    
	    
	    
	    
	    
}

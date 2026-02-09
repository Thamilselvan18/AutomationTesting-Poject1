package Zpfm; //2


import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;


public class Page {

	
	
	

	    WebDriver driver;
	    WebDriverWait wait;

	    public Page(WebDriver driver) {
	        this.driver = driver;
	        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        PageFactory.initElements(driver, this);
	    }

	    // -------- PAGE ELEMENTS --------
	    @FindBy(linkText = "Sign In")
	    WebElement signInLink;

	    @FindBy(name = "username")
	    WebElement usernameInput;

	    @FindBy(name = "password")
	    WebElement passwordInput;

	    @FindBy(name = "signon")
	    WebElement signInButton;

	    @FindBy(xpath = "//input[@type='text']")
	    WebElement searchBox;

	    @FindBy(name = "searchProducts")
	    WebElement searchButton;
	    
	    @FindBy(xpath = "//div[@id='Content']/div[2]/table/tbody/tr[2]/td[2]/b/a")
	    WebElement goldfishLink;

	    @FindBy(xpath = "//div[@id='Catalog']/table/tbody/tr[2]/td[1]")
	    WebElement firstItemLink;

	    @FindBy(xpath = "//div[@id='Content']/div[2]/table/tbody/tr[7]/td/a")
	    WebElement addToCartButton;
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    

	    @FindBy(xpath = "//input[@name='quantity']")
	    WebElement quantityInput;

	    @FindBy(xpath = "//input[@value='Update']")
	    WebElement updateButton;
	    

	    @FindBy(xpath = "//a[text()='Proceed to Checkout']")
	    WebElement proceedCheckout;

	    @FindBy(name = "order.cardType")
	    WebElement cardTypeSelect;

	    @FindBy(name = "order.expiryDate")
	    WebElement expiryDateInput;

	    @FindBy(name = "order.billToFirstName")
	    WebElement firstNameInput;

	    @FindBy(name = "order.billToLastName")
	    WebElement lastNameInput;

	    @FindBy(name = "order.billAddress1")
	    WebElement address1Input;

	    @FindBy(name = "order.billAddress2")
	    WebElement address2Input;

	    @FindBy(name = "order.billCity")
	    WebElement cityInput;

	    @FindBy(name = "order.billState")
	    WebElement stateInput;

	    @FindBy(name = "order.billZip")
	    WebElement zipInput;

	    @FindBy(name = "order.billCountry")
	    WebElement countryInput;

	    @FindBy(xpath = "//input[@value='Continue']")
	    WebElement continueButton;

	    @FindBy(xpath = "//a[@href='/actions/Order.action?newOrder=&confirmed=true']")
	    WebElement confirmOrderLink;

	    // -------- ACTION METHODS --------

	    public void login(String username, String password) throws InterruptedException {
	        wait.until(ExpectedConditions.elementToBeClickable(signInLink)).click();
	        usernameInput.sendKeys(username);
	        passwordInput.clear();
	        passwordInput.sendKeys(password);
	        signInButton.click();

	        try {
	            Alert al = driver.switchTo().alert();
	            Thread.sleep(1500);
	            al.accept();
	        } catch (NoAlertPresentException e) {
	            System.out.println("No alert present");
	        }
	    }

	    public void searchAndSelectFish() {
	        wait.until(ExpectedConditions.elementToBeClickable(searchBox)).sendKeys("fish");
	        searchButton.click();
	        wait.until(ExpectedConditions.elementToBeClickable(goldfishLink)).click();
	        wait.until(ExpectedConditions.elementToBeClickable(firstItemLink)).click();
	        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton)).click();
	    }

	    public void updateCart() {
	    	quantityInput.click();
	    	quantityInput.sendKeys("2");
	    	updateButton.click();
	    	
			/*
			 * wait.until(ExpectedConditions.elementToBeClickable(quantityInput)).clear();
			 * quantityInput.sendKeys(String.valueOf(quantity));
			 * wait.until(ExpectedConditions.elementToBeClickable(updateButton)).click();
			 */
	    }

	    public void proceedToCheckout() {
	        wait.until(ExpectedConditions.elementToBeClickable(proceedCheckout)).click();
	    }

	    public void fillPaymentAndBilling() {
	        new Select(cardTypeSelect).selectByIndex(1);
	        expiryDateInput.clear();
	        expiryDateInput.sendKeys("06/25");

	        firstNameInput.clear();
	        firstNameInput.sendKeys("Ram");

	        lastNameInput.clear();
	        lastNameInput.sendKeys("R");

	        address1Input.clear();
	        address1Input.sendKeys("add12,1street");

	        address2Input.clear();
	        address2Input.sendKeys("street2,city2");

	        cityInput.clear();
	        cityInput.sendKeys("kovai");

	        stateInput.clear();
	        stateInput.sendKeys("TN");

	        zipInput.clear();
	        zipInput.sendKeys("641001");

	        countryInput.clear();
	        countryInput.sendKeys("India");

	        continueButton.click();
	        confirmOrderLink.click();
	    }
	}


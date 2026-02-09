package Zpfm;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PetStorePage {

	WebDriver driver;

	public PetStorePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// ------------------ LOCATORS --------------------

	@FindBy(xpath = "//div[@id='Catalog']/table/tbody/tr[2]/td[5]")
	WebElement fishItem;

	@FindBy(xpath = "//div[@id='Cart']/form/table/tbody/tr[2]/td[5]//input")
	WebElement quantityBox;

	@FindBy(name = "updateCartQuantities")
	WebElement updateCart;

	@FindBy(linkText = "Proceed to Checkout")
	WebElement checkoutBtn;

	@FindBy(name = "username")
	WebElement username;

	@FindBy(name = "password")
	WebElement password;

	@FindBy(xpath = "//input[@value='Login']")
	WebElement loginBtn;

	@FindBy(name = "img_cart")
	WebElement cartBtn;

	@FindBy(xpath = "//a[@href='/actions/Order.action?newOrderForm=']")
	WebElement newOrderForm;

	@FindBy(xpath = "//select[@name='order.cardType']")
	WebElement cardType;

	@FindBy(xpath = "//input[@name='order.expiryDate']")
	WebElement expiry;

	@FindBy(name = "order.billToFirstName")
	WebElement firstName;

	@FindBy(name = "order.billToLastName")
	WebElement lastName;

	@FindBy(name = "order.billAddress1")
	WebElement address1;

	@FindBy(name = "order.billAddress2")
	WebElement address2;

	@FindBy(name = "order.billCity")
	WebElement city;

	@FindBy(name = "order.billState")
	WebElement state;

	@FindBy(name = "order.billZip")
	WebElement zip;

	@FindBy(name = "order.billCountry")
	WebElement country;

	@FindBy(xpath = "//input[@value='Continue']")
	WebElement continueBtn;

	@FindBy(xpath = "//a[@href='/actions/Order.action?newOrder=&confirmed=true']")
	WebElement confirmBtn;

	// ------------------ METHODS --------------------

	public void clickFishItem() {
		fishItem.click();
	}

	public void setQuantity(String qty) {
		quantityBox.clear();
		quantityBox.sendKeys(qty);
	}

	public void updateCart() {
		updateCart.click();
	}

	public void proceedCheckout() {
		
		//checkoutBtn.click();
	//	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	  //  wait.until(ExpectedConditions.elementToBeClickable(checkoutBtn)).click();
	}

	public void login(String user, String pass) {
		username.sendKeys(user);
		password.clear();
		password.sendKeys(pass);
		loginBtn.click();
	}

	public void openCart() {
		cartBtn.click();
	}

	public void startNewOrder() {
		newOrderForm.click();
	}

	public void selectCard(int index) {
		new Select(cardType).selectByIndex(index);
	}

	public void setExpiry(String ex) {
		expiry.clear();
		expiry.sendKeys(ex);
	}

	public void setBillingDetails(String fn, String ln, String ad1, String ad2, String ct, String st, String zp, String co) {
		firstName.clear();
		firstName.sendKeys(fn);

		lastName.clear();
		lastName.sendKeys(ln);

		address1.clear();
		address1.sendKeys(ad1);

		address2.clear();
		address2.sendKeys(ad2);

		city.clear();
		city.sendKeys(ct);

		state.clear();
		state.sendKeys(st);

		zip.clear();
		zip.sendKeys(zp);

		country.clear();
		country.sendKeys(co);
	}

	public void clickContinue() {
		continueBtn.click();
	}

	public void confirmOrder() {
		confirmBtn.click();
	}

}
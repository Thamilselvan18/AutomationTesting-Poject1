package Zpfm; //PetStore page

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class logTest {

	public static void main(String[] args) throws InterruptedException, IOException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://petstore.octoperf.com/actions/Catalog.action?viewProduct=&productId=FI-SW-01");

		PetStorePage p = new PetStorePage(driver);

		p.clickFishItem();
		p.setQuantity("2");
		p.updateCart();
		p.proceedCheckout();

		p.login("j2ee", "j2ee");

		Thread.sleep(3000);
		p.openCart();
		p.startNewOrder();

		p.selectCard(1);
		p.setExpiry("06/25");

		p.setBillingDetails(
				"Ram", 
				"R", 
				"add12,1street", 
				"street2,city2",
				"kovai", 
				"TN", 
				"64****", 
				"India"
		);

		p.clickContinue();
		Thread.sleep(2000);
		p.confirmOrder();
	}
}



package Testng;  //test sucess

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class test {

	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://petstore.octoperf.com/actions/Catalog.action?viewProduct=&productId=FI-SW-01");
		
		driver.findElement(By.xpath("//div[@id=\"Catalog\"]/table/tbody/tr[2]/td[5]")).click();

		WebElement add= driver.findElement(By.xpath("//div[@id=\"Cart\"]/form/table/tbody/tr[2]/td[5]//input"));
		add.click();
		add.clear();
		add.sendKeys("2");
		
		driver.findElement(By.xpath("//input[@name=\"updateCartQuantities\"]")).click();
		
		driver.findElement(By.linkText("Proceed to Checkout")).click();

		
		
		
		WebElement name=	driver.findElement(By.name("username"));
		name.click();
     name.sendKeys("j2ee");
     
     
     WebElement pass=	driver.findElement(By.name("password"));
     pass.click();
	pass.clear();
     pass.sendKeys("j2ee");
     
     driver.findElement(By.xpath("//input[@value=\"Login\"]")).click();
     
     Thread.sleep(4000);
     driver.findElement(By.name("img_cart")).click();
     
     driver.findElement(By.xpath("//a[@href=\"/actions/Order.action?newOrderForm=\"]")).click();
     
     WebElement select = driver.findElement(By.xpath("//select[@name=\"order.cardType\"]"));
     Select section = new Select(select);
     section.selectByIndex(1);
     
    WebElement ex= driver.findElement(By.xpath("//input[@name=\"order.expiryDate\"]"));
    ex.click();
     Thread.sleep(1500);
     ex.clear();
     ex.sendKeys("06/25");
     
   driver.findElement(By.name("order.billToFirstName")).clear();
   
  driver.findElement(By.name("order.billToFirstName")) .sendKeys("Ram");
    
   WebElement ln =driver.findElement(By.name("order.billToLastName"));
   ln.click();
   Thread.sleep(1500);
   ln.clear();
   Thread.sleep(1500);
   ln.sendKeys("R");
   
   WebElement adds =   driver.findElement(By.name("order.billAddress1"));
   adds.click();
   Thread.sleep(1500);
   adds.clear();
   Thread.sleep(1500);
   adds.sendKeys("add12,1street");
   
      WebElement add1 = driver.findElement(By.name("order.billAddress2"));
      add1.click();
      add1.clear();
      Thread.sleep(1500);
      add1.sendKeys("street2,city2");
      
  WebElement city=    driver.findElement(By.name("order.billCity"));
  city.click();
  city.clear();
  Thread.sleep(1500);
  city.sendKeys("kovai");
  
   WebElement state=   driver.findElement(By.name("order.billState"));
   state.click();
   state.clear();
   Thread.sleep(1500);
   state.sendKeys("TN");
   
   WebElement zip=   driver.findElement(By.name("order.billZip"));
   zip.click();
   zip.clear();
   Thread.sleep(1500);
   zip.sendKeys("64****");
   
    WebElement co =  driver.findElement(By.name("order.billCountry"));
    co.click();co.clear();
    Thread.sleep(1500);
    co.sendKeys("India");
    
    driver.findElement(By.xpath("//input[@value=\"Continue\"]")).click();
    
    Thread.sleep(2000);
    driver.findElement(By.xpath("//a[@href=\"/actions/Order.action?newOrder=&confirmed=true\"]")).click();
    
 
     
	}

}

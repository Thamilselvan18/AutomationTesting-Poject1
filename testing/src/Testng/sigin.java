package Testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class sigin {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://petstore.octoperf.com/actions/Catalog.action");
		
		driver.findElement(By.linkText("Sign In")).click();
		
	WebElement name=	driver.findElement(By.name("username"));
				name.click();
	         name.sendKeys("j2ee");
	         
	         
	         WebElement pass=	driver.findElement(By.name("password"));
	         pass.click();
			pass.clear();
	         pass.sendKeys("j2ee");
	         
	         driver.findElement(By.xpath("//input[@value=\"Login\"]")).click();
	         
	       WebElement search=  driver.findElement(By.xpath("//input[@type=\"text\"]"));
	       search.click();
	       search.sendKeys("fish");
	       
	       driver.findElement(By.xpath("//input[@value=\"Search\"]")).click();
	       
	       
	       
	       
	       
	       
	       
	}

}

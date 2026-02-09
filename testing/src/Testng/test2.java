package Testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class test2 {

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
		
     // WebElement search =  driver.findElement(By.cssSelector("input[name='keyword']"));
      //search.click();
      //search.sendKeys("fish");
      
      //driver.findElement(By.cssSelector("input[value=\"Search\"]")).click();
      
        driver.findElement(By.xpath("//img[@src='../images/fish_icon.gif']")).click();
        
        driver.findElement(By.cssSelector("a[href='/actions/Catalog.action?viewProduct=&productId=FI-SW-01']"))
        .click();
        
        driver.findElement(By.xpath("//div[@id=\"Catalog\"]/table/tbody/tr[2]/td[5]/a"));
    
      //  driver.findElement(By.xpath("//a[@href='/actions/Catalog.action?viewItem=&itemId=EST-1']")).click();
        
   //     driver.findElement(By.xpath("//a[@href=\"/actions/Cart.action?addItemToCart=&workingItemId=EST-1\"]"));
      
   //   driver.findElement(By.partialLinkText("Salt Water fish from Australia")).click();
      
  //	driver.findElement(By.xpath("//div[@id=\"Catalog\"]/table/tbody/tr[2]/td[5]")).click();

	}

}

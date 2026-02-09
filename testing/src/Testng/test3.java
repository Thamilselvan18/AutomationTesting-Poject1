package Testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class test3 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://jpetstore.aspectran.com/");
		
		driver.findElement(By.linkText("Sign In")).click();
		
		WebElement name=	driver.findElement(By.name("username"));
		name.click();
		name.clear();
        name.sendKeys("j2ee");
     
     
        WebElement pass=	driver.findElement(By.name("password"));
        pass.click();
	    pass.clear();
        pass.sendKeys("j2ee");
        
        driver.findElement(By.xpath("//button[text()=\"Login\"]")).click();
		

	}

}

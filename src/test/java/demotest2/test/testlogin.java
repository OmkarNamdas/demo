package demotest2.test;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;  
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.testng.Assert;
//import org.testng.annotations.Test;


public class testlogin {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		// Launch web browser
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\hp\\eclipse-workspace\\demo2\\Driver\\chromedriver-win64\\chromedriver.exe");
		//chrome driver instantinate
		WebDriver driver = new ChromeDriver();
	
		// navigate web page
		driver.navigate().to("https:\\www.google.com");
		
		// Maximum Screen Resolution
		driver.manage().window().maximize();
		//--------------------------------------------------------------------------------------
		//navigate web-site Lead Victor 
		driver.get("https://www.saucedemo.com/v1/");
		
		driver.findElement(By.tagName("input")).sendKeys("standard_user");
		driver.findElement(By.name("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
		
		//switch current window
		String currentWindowHandle = driver.getWindowHandle();
		driver.switchTo().window(currentWindowHandle);
		
		// Count that related product name same name
	    List <WebElement> elementsList = driver.findElements(By.partialLinkText("Sauce"));
		System.out.println("Element Size:"+ elementsList.size());
		
		//open that link/product with LinkText / PartialLinkText
		driver.findElement(By.linkText("Sauce Labs Backpack")).click();
		
		//driver.findElement(By.partialLinkText("T-Shirt")).click();
		Thread.sleep(5000);
		
		// Add cart with css selector locate add cart button using tag.value of class name
		 driver.findElement(By.cssSelector("button.btn_primary ")).click();
		 
		// Add cart with css selector with sub string method locate add cart button using tag[attribute$=substring] of class name
		 //driver.findElement(By.cssSelector("button[name$=backpack]")).click();
		 Thread.sleep(5000);
		 driver.findElement(By.cssSelector("a.shopping_cart_link ")).click();
		 Thread.sleep(5000);
		
		//web page close
		 driver.close();
	   
		//close web browser
		//driver.quit();
	
	
	}

}

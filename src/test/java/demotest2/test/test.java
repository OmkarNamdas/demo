package demotest2.test;

import org.openqa.selenium.WebDriver;  
import org.openqa.selenium.chrome.ChromeDriver;

public class test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
				//Launch chrome web
				System.setProperty("webdriver.chrome.driver", "C:\\Users\\hp\\eclipse-workspace\\demo2\\Driver\\chromedriver-win64\\chromedriver.exe");
				WebDriver driver = new ChromeDriver();
				
			//Launch web page
				driver.navigate().to("https:\\www.google.com");
				
				//open web page
		
	} 

}

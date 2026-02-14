package demotest2.test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class TestLV {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

				//leadVictor
				System.setProperty("webdriver.chrome.driver", "C:\\Users\\hp\\eclipse-workspace\\demo2\\Driver\\chromedriver-win64\\chromedriver.exe");
			    ChromeOptions options= new ChromeOptions();
			    ChromeDriver driver =new ChromeDriver(options);
			    driver.manage().window().maximize();
			    
			    driver.get("http://104.211.155.111:8085/Home/Login");
			    //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			    
			    driver.findElement(By.name("loginUsername")).sendKeys("hiren.acharya@thinkinno.com");
			    driver.findElement(By.name("loginPassword")).sendKeys("123456");
			    driver.findElement(By.id("btnLogin")).click();
			    
			    String currentWindowHandle = driver.getWindowHandle();
			    driver.switchTo().window(currentWindowHandle);
			    
			    driver.findElement(By.linkText("Refer")).click();
			    //WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(10));
			   // wait.until(ExpectedConditions.visibilityOfElementLocated((By.xpath("//span[@class='badge badge-notify']"))));
			    
			    driver.findElement(By.cssSelector("a.btn-notification")).click();
			    
			   // Thread.sleep(1000);
			    
			    //driver.findElement(By.cssSelector("a.btn-notification")).click();
			   
			    //Thread.sleep(5000);
			    //driver.findElement(By.xpath("img[@]"))
			    driver.close();
			}

		
	}



package demotest2.test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
public class DirectPO {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\hp\\eclipse-workspace\\demo2\\Driver\\chromedriver-win64\\chromedriver.exe");
		ChromeOptions options= new ChromeOptions(); //chrome driver instantiate
		ChromeDriver driver =new ChromeDriver(options); // launch chrome driver
		driver.manage().window().maximize();

		driver.get("http://40.80.91.220/SDUU_LIVE_TEST/Default.aspx"); // open web page
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.findElement(By.name("Login1$UserName")).sendKeys("c1439");
		driver.findElement(By.name("Login1$Password")).sendKeys("passwd@1");
		driver.findElement(By.id("Login1_LoginButton")).click();
		// Changes to new window
		String currentWindowHandle = driver.getWindowHandle();
		driver.switchTo().window(currentWindowHandle);
		//Click On SRM Transaction
		driver.findElement(By.linkText("SRM Transaction")).click();
		Thread.sleep(5000);

		// Changes to new window
		String currentWindowHandle2 = driver.getWindowHandle();
		driver.switchTo().window(currentWindowHandle2);
		// Click On Direct PO 
		driver.findElement(By.partialLinkText("Direct PO")).click();
		// Direct PO Form
		Thread.sleep(3000);
		// driver.manage().timeouts().implicitlyWait(30);
//		driver.findElement(By.xpath("//input[@id='btnShowHide']")).click();
//		Thread.sleep(9000);
//		WebElement element = driver.findElement(By.name("ddlSearchFilter_Item"));
//		Select dropdown = new Select(element);

//		dropdown.selectByVisibleText("2 MODULE METAL BOX");
//
//		WebElement element1 = driver.findElement(By.name("ddlSearchFilter_Item"));
//		Select dropdown1 = new Select(element1);
//
//		dropdown.selectByVisibleText("A3S ENTERPRISES");
//			    driver.findElement(By.id("//input[@id='txtBasicInformation_PONo']	")).sendKeys("12313334");
//			    driver.findElement(By.("")).sendKeys("");
//			    driver.findElement(By.("")).sendKeys("");
//			    driver.findElement(By.("")).sendKeys("");
//			    driver.findElement(By.("")).sendKeys("");
//			    driver.findElement(By.("")).sendKeys("");
//			    driver.findElement(By.("")).sendKeys("");
//			    driver.findElement(By.("")).sendKeys("");
//			    driver.findElement(By.("")).sendKeys("");
//			    driver.findElement(By.("")).sendKeys("");
//			    driver.findElement(By.("")).sendKeys("");
//			    driver.findElement(By.("")).sendKeys("");

	//		    driver.findElement(By.id("Login1_LoginButton")).click();


		
		driver.close();
	}

}

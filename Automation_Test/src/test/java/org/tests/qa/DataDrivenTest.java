package org.tests.qa;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;


public class DataDrivenTest {
	
	public static WebDriver driver;
	
	@BeforeMethod
	public void setup() {
		
		driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/");
		
	}
	
	@Test(dataProvider = "getData")
	public void TC001_Login(String un, String pwd) {
		
		driver.findElement(By.id("user-name")).sendKeys(un);
		driver.findElement(By.id("password")).sendKeys(pwd);
		driver.findElement(By.id("login-button")).click();
		
		WebElement product = driver.findElement(By.xpath("//span[text()='Products']"));
		String actualtext = product.getText();
		
		Assert.assertEquals(actualtext, "Products");
		Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html" , "Url didn't Match");
		
		System.out.println(driver.getTitle());
	
	}
	
		@DataProvider
		public Object[][] getData() {
			Object[][] obj=new Object[3][2];
			obj[0][0]="standard_user";
			obj[0][1]="secret_sauce";
			
			obj[1][0]="visual_user";
			obj[1][1]="secret_sauce";
			
			obj[2][0]="locked_out_user";
			obj[2][1]="secret_sauce";
			
			return obj;
			
			
		}
		
		@AfterMethod
		public void teardown() throws InterruptedException {
			Thread.sleep(2000);
			driver.quit();
		}
		
	}



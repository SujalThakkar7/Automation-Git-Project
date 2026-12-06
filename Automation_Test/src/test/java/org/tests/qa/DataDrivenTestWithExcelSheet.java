package org.tests.qa;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.utilities.qa.ExcelReader;


public class DataDrivenTestWithExcelSheet {
	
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
		public Object[][] getdata() throws EncryptedDocumentException, IOException {
			
			Object [][] obj=ExcelReader.getTestData("LoginData");
			return obj;
			
			
		}
		
		@AfterMethod
		public void teardown() throws InterruptedException {
			Thread.sleep(2000);
			driver.quit();
		}
		
	}



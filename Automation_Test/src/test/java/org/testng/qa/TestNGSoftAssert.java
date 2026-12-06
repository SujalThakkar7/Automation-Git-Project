package org.testng.qa;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TestNGSoftAssert {
	
	public static WebDriver driver;
	public SoftAssert soft; 
	
	@BeforeMethod
	public void setup () {
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/");
		soft=new SoftAssert();
	}

	@Test
	public void TC001_Login() {
		
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
		
		soft.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html", "Url didn't match");
		
		System.out.println(driver.getTitle());
	}
	
	@AfterMethod
	public void teardown() throws InterruptedException { 
	Thread.sleep(2000);
	soft.assertAll();
	driver.quit();
	
}

}

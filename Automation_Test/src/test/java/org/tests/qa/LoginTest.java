package org.tests.qa;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.pages.qa.LoginPage;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class LoginTest {
	
	private WebDriver driver;
	private LoginPage lp;
	
	@BeforeMethod
	public void setup() {
		driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/");
		
		lp = new LoginPage(driver);
	}
	@Test
	public void TC001_Login() {
		lp.loginOfSauceDemo("standard_user", "secret_sauce");
		Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html" , "Url didn't Match");
	}
	
	@AfterMethod
	public void tearDown() throws InterruptedException {
	Thread.sleep(2000);
	driver.quit();
}
	
}

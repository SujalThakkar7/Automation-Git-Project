package org.tests.qa;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.pages.qa.HomePage;
import org.pages.qa.LoginPage;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HomeTest {
	
	private WebDriver driver; 
	private LoginPage lp; 
	private HomePage hp; 
	
	@BeforeMethod
	public void setup() {
		
		driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/");
		
		lp = new LoginPage(driver);
		hp = new HomePage(driver);
		
		lp.loginOfSauceDemo("standard_user", "secret_sauce");
	}
	
	@Test
	public void TC001_VerifyHomePage() {
		Assert.assertEquals(hp.getPageTitle(), "Products", "Home Page Title didn't Match");
	}
	
	@Test
	public void TC002_VerifyProductNames() {
		hp.getAllProductNames();
		
	}

	@Test
	public void TC003_VerifyProductPrices() {
		hp.getAllProductPrices();
		
	}
	
	@Test
	public void TC004_AddAllProductsToCart() {
		hp.getAllProductToCart();
		
	//for (WebElement btn : addToCartBtns) { //
        //btn.click();//
   
		
	}

	@Test
	public void TC005_OpenShoppingCart() {
		hp.openCart();
		driver.findElement(By.className("shopping_cart_link")).click();
		
	}
	
	@AfterMethod
	public void tearDown() throws InterruptedException {
		Thread.sleep(2000);
		driver.quit();
		
	}
}

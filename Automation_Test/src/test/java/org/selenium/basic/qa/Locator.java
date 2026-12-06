package org.selenium.basic.qa;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locator {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		
		//driver.findElement(By.linkText("Forgotten password?")).click();
		
		driver.findElement(By.partialLinkText("Forgotten")).click();
		
		//cSS Selector
		
		driver.get("https://www.saucedemo.com/"); // Move to another application
		
		driver.findElement(By.cssSelector("input#user-name")).sendKeys("standard_user");
		
		driver.findElement(By.cssSelector("input[placeholder=Password]")).sendKeys("secret_sauce");
	
		driver.findElement(By.cssSelector("input[type=submit]")).click();
		
		Thread.sleep(5000);
		driver.quit();
		

	}

}

package org.selenium.handling.qa;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ValidationMethods {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("www.facebook.com");
		driver.manage().window().maximize();
		
		WebElement account = driver.findElement(By.id("//span[text()='Create new account']"));
		
		boolean status = account.isDisplayed();
		System.out.println(status);
		
		if (account.isDisplayed() && account.isEnabled()) {
			account.click();
		} else {
			System.out.println("Account creation is not available");
		}
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		WebElement male = driver.findElement(By.id("male"));
		
		if (male.isDisplayed() && male.isSelected()) {
		System.out.println("Male is already selected");
		} else {
			male.click();
			System.out.println(male.isSelected());
		}
			
		Thread.sleep(5000);
		driver.quit();

	}

}

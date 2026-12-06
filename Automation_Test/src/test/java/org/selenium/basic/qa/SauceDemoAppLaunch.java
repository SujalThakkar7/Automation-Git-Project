package org.selenium.basic.qa;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SauceDemoAppLaunch {

	public static void main(String[] args) {
		
		// Launch The Browser
		WebDriver driver = new ChromeDriver();
		
		// Enter URL
		driver.get("https://www.saucedemo.com/");
		
		//Maximize
		driver.manage().window().maximize();
				
		//Delete the cookies
		driver.manage().deleteAllCookies();
				
		//close the browser
		driver.quit();
	}

}

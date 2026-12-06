package org.selenium.basic.qa;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SauceDemoAppLaunch2 {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");

		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		
		String titleofSauceDemo=driver.getTitle();
		System.out.println(titleofSauceDemo);
		
		System.out.println(driver.getCurrentUrl());
		
		System.out.println(driver.getPageSource());
		
	}

}

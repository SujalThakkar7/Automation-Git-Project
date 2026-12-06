package org.selenium.handling.qa;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement countries=driver.findElement(By.id("country"));
		
		Select sc=new Select(countries);
		//sc.selectByVisibleText("India");
		//sc.selectByValue("france");
		sc.selectByIndex(2);
		
		List<WebElement> allList=sc.getOptions();
		for (WebElement all:allList) {
		
		System.out.println(all.getText());
		
		if (all.getText().equals("Brazil")) {
			all.click();
		}
		
		Thread.sleep(5000);
		driver.quit();

	}

	}
	
}

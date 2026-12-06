package org.selenium.handling.qa;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DropDown_BootStrapDropDown {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://jqueryui.com/selectmenu/");
		driver.manage().window().maximize();
		
		driver.switchTo().frame(0);
		
		WebElement speeds = driver.findElement(By.xpath("//span[@id='speed-button']"));
		speeds.click();
		
		List<WebElement> allElements = driver.findElements(By.xpath("//ul[@id='speed-menu']/li"));
		
		for (WebElement all:allElements) {
		String value = all.getText();
		
		if (value.equals("Fast")) {
			all.click();
		}
		

	}
		
		Thread.sleep(5000);
		driver.quit();
	}

}

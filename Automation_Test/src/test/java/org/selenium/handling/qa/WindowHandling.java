package org.selenium.handling.qa;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandling {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/browser-windows");
		driver.manage().window().maximize();
		
		String parentWinID = driver.getWindowHandle();
		System.out.println(parentWinID);
		
		driver.findElement(By.id("windowButton")).click();
		
		Set<String> allWindows = driver.getWindowHandles();
		
		for (String all : allWindows) {
			System.out.println(all);
			if (all.equals(parentWinID)) {
				driver.switchTo().window(all);
				driver.manage().window().fullscreen();
				
			}
		}
				
		driver.switchTo().defaultContent();
		
		List<String> all = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(all.get(9));
		driver.manage().window().maximize();
		
		Thread.sleep(5000);
		driver.quit();
	}

}

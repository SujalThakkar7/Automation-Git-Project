package org.selenium.handling.qa;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;


public class FrameHandling {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//Navigation Methods
		driver.navigate().to("https://demo.automationtesting.in/Frames.html");
		driver.navigate().back();
		driver.navigate().forward();
		driver.navigate().refresh();
		
		//driver.switchTo().frame(2);
		//driver.switchTo().frame("SingleFrame");
		driver.switchTo().frame(driver.findElement(By.id("singleframe")));
		
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("iFrame");
		
		Thread.sleep(5000);
		driver.quit();
		
	}

}

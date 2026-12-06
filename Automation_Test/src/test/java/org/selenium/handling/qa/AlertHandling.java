package org.selenium.handling.qa;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertHandling {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/alerts");
		driver.manage().window().maximize();
		
		driver.findElement(By.id("alertButton")).click();
		Alert alert=driver.switchTo().alert();
		alert.accept();
		
		driver.findElement(By.id("confirmButton")).click();
		Alert confAlert=driver.switchTo().alert();
		//confAlert.dismiss();
		System.out.println(confAlert.getText());
		confAlert.accept();
		
		//prompt alert
		driver.findElement(By.id("promtButton")).click();
		Alert promptAlert=driver.switchTo().alert();
		System.out.println(promptAlert.getText());
		promptAlert.sendKeys("Abc Prompt Alert");
		promptAlert.accept();
		
		Thread.sleep(5000);
		driver.quit();

	}

}

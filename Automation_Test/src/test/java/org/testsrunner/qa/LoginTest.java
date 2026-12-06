package org.testsrunner.qa;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.base.qa.TestBase;
import org.pages.qa.LoginPage;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.utilities.qa.ExcelReader;

public class LoginTest extends TestBase {
	
	
	LoginPage lp;
	public LoginTest() throws IOException {
		super();
	
	}
	
	@BeforeMethod
	public void setUp() {
		initialization();
		lp = new LoginPage(driver);
	}
	
	@Test(dataProvider = "getData")
	public void TC001_Login(String un, String pwd) {
		lp.loginOfSauceDemo(un, pwd);
	}
	
	@DataProvider
	public Object[][] getData() throws EncryptedDocumentException, IOException {
		Object [][] obj=ExcelReader.getTestData("Sheet1");
		return obj;
	}
	
	@AfterMethod
	public void tearDown() {
		driver.quit();
		
	}
	
}

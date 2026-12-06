package org.testng.qa;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNGAnnotation2 {

	@BeforeSuite
	public void bSuite() {
		System.out.println("Before Suite--- 1 time execution");
	}
	
	@BeforeTest
	public void bTest() {
		System.out.println("Before Test--- 1 time execution");
	}
	
	@BeforeClass
	public void bClass() {
		System.out.println("Before Class--- 1 time execution for that class");
	}
	
	@BeforeMethod
	public void bMethod() {
		System.out.println("Before Method--- Many time execution for that @Test");
	}
	
	@Test
	
	public void TC001() {
		System.out.println("TC001");
	}
	
	@Test
	
	public void TC002() {
		System.out.println("TC002");
	}
	
	@AfterMethod
	public void aMethod() {
		System.out.println("After Method--- After every @Test");
	}
	
	@AfterClass
	public void aClass() {
		System.out.println("After Class--- Only one time for this class");
	}
	
	@AfterTest
	public void aTest() {
		System.out.println("After Test--- Only one time for all classes");
	}
	
	@AfterSuite
	public void aSuite() {
		System.out.println("After Suite--- Only one time for all classes at very last");
	}
}

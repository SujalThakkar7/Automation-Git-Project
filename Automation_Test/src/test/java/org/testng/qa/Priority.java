package org.testng.qa;

import org.testng.annotations.Test;

public class Priority {
	
	@Test(priority = 1)
	public void login() {
		System.out.println("Login");
	}
	
	@Test(priority = -2)
	public void home() {
		System.out.println("Home");
	}
	
	@Test
	public void login1() {
		System.out.println("Login1");
	}
	
	@Test
	public void login2() {
		System.out.println("Login2");
	}

}

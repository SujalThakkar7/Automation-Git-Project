package org.testng.qa;

import org.testng.annotations.Test;

public class Grouping {
	
	@Test(priority = 1, groups = {"FB"})
	public void FBlogin() {
		System.out.println("FB Login");
	}
	
	@Test(priority = 2, groups = {"FB"})
	public void FBhome() {
		System.out.println("FB Home");
	}
	
	@Test(groups = {"AMAZON"})
	public void Amazonlogin1() {
		System.out.println(" Amazon Login1");
	}
	
	@Test(groups = {"AMAZON"})
	public void AmazonHome() {
		System.out.println("Amazon Home");

}
	
}

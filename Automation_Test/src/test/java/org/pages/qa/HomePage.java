package org.pages.qa;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class HomePage {
	
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);

	}
	
	@FindBy(className = "title")
	private WebElement pageTitle;
	
	@FindBy(className = "inventory_item")
	private List<WebElement> products;
	
	@FindBy(className = "inventory_item_name")
	private List<WebElement> productNames;
	
	@FindBy(className = "inventory_item_price")
	private List<WebElement> productPrices; 
	
	@FindBy(className = "btn_inventory")
	private	List<WebElement> addToCartBtns; 
	
	@FindBy(className = "shopping_cart_link")
	private WebElement cart;
	
	@FindBy(className = "product_sort_container")
	private WebElement sortDropdown;
	
	@FindBy(className = "react-burger-menu-btn")
	private WebElement menuBtn;
	
	@FindBy(className = "logout_sidebar_link")
	private WebElement logoutBtn;
	
	public String getPageTitle() {
		return pageTitle.getText();
		
	}
	
	public void getAllProductNames() {
		
		for (WebElement name : productNames) {
			System.out.println(name.getText());
		}
	}
	
	public void getAllProductPrices() {
		
		for (WebElement price : productPrices) {
			System.out.println(price.getText());
	
		}
		
	}
	
	public void getAllProductToCart() {
		
		for (WebElement btn : addToCartBtns) {
			System.out.println(btn.getText());
	
		}
		
	}
	
	public void openCart() {
		cart.click();
		
	}
		
	public void sortProducts(String value) {
		Select select = new Select(sortDropdown);
		select.selectByVisibleText(value);
	}
	
	public void openMenu() {
		menuBtn.click();
		
	}
	
	public void logout() {
		logoutBtn.click();
	}
}
	



	


	


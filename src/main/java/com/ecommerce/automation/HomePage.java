package com.ecommerce.automation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	WebDriver driver;

	@FindBy(className = "title")
	WebElement pageTitle;

	@FindBy(id = "shopping_cart_container")
	WebElement cartIcon;

	@FindBy(id = "react-burger-menu-btn")
	WebElement menuButton;

	@FindBy(id = "logout_sidebar_link")
	WebElement logoutLink;

	@FindBy(className = "inventory_item")
	WebElement firstProduct;

	@FindBy(id = "add-to-cart-sauce-labs-backpack")
	WebElement addToCartButton;

	public HomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public String getPageTitle() {
		return pageTitle.getText();
	}

	public void clickCart() {
		cartIcon.click();
	}

	public void clickMenu() {
		menuButton.click();
	}

	public void clickLogout() {
		menuButton.click();
		logoutLink.click();
	}

	public void clickFirstProduct() {
		firstProduct.click();
	}

	public void addFirstProductToCart() {
		addToCartButton.click();
	}

	public boolean isCartDisplayed() {
		return cartIcon.isDisplayed();
	}
}

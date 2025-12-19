package com.ecommerce.automation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {
	WebDriver driver;

	@FindBy(css = ".inventory_details_name")
	WebElement productName;

	@FindBy(css = ".inventory_details_price")
	WebElement productPrice;

	@FindBy(css = "button[id^='add-to-cart']")
	WebElement addToCartButton; // works for any product

	@FindBy(id = "back-to-products")
	WebElement backButton;

	public ProductPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public String getProductName() {
		return productName.getText();
	}

	public String getProductPrice() {
		return productPrice.getText();
	}

	public void addToCart() {
		addToCartButton.click();
	}

	public void goBack() {
		backButton.click();
	}
}

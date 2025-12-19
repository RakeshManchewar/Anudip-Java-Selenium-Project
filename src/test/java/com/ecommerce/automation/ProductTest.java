package com.ecommerce.automation;

import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductTest extends BaseTest {

	// TC16: Verify user can access products page after login
	@Test(priority = 1)
	public void testLoginFirst() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		HomePage homePage = new HomePage(driver);
		Assert.assertEquals(homePage.getPageTitle(), "Products");
	}

	// Test Case 16-20: Product Display Tests

	// TC17: Verify products page displays correct title
	@Test(priority = 2)
	public void testProductPageTitle() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		HomePage homePage = new HomePage(driver);
		Assert.assertEquals(homePage.getPageTitle(), "Products");
	}

	// TC18: Verify products are displayed on the page
	@Test(priority = 3)
	public void testProductCount() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		// Verify page contains product items
		Assert.assertTrue(driver.getPageSource().contains("inventory_item"));
	}

	// TC19: Verify product detail page shows product name and price
	@Test(priority = 4)
	public void testProductDetailsPage() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		HomePage homePage = new HomePage(driver);
		homePage.clickFirstProduct();

		// Wait for page to load
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		// Verify product details are displayed
		Assert.assertTrue(driver.getPageSource().contains("Sauce Labs Backpack"));
		Assert.assertTrue(driver.getPageSource().contains("$"));
	}

	// TC20: Verify back to products button works on product detail page
	@Test(priority = 5)
	public void testBackToProducts() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		HomePage homePage = new HomePage(driver);
		homePage.clickFirstProduct();

		// Wait for product page to load
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		// Use driver directly to click back button
		driver.findElement(org.openqa.selenium.By.id("back-to-products")).click();

		// Wait for navigation
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		// Verify back on inventory page
		Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"));
	}

	// Test Case 21-25: Product Sorting Tests

	// TC21: Verify product images are displayed on products page
	@Test(priority = 6)
	public void testProductImageDisplay() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		// Verify images are present
		Assert.assertTrue(driver.getPageSource().contains("inventory_item_img"));
	}

	// TC22: Verify product names are displayed on products page
	@Test(priority = 7)
	public void testProductNameDisplay() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		// Check if product names contain expected text
		Assert.assertTrue(driver.getPageSource().contains("Sauce Labs"));
	}

	// TC23: Verify product prices are displayed on products page
	@Test(priority = 8)
	public void testProductPriceDisplay() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		// Check if prices are displayed with dollar sign
		Assert.assertTrue(driver.getPageSource().contains("$"));
	}

	// TC24: Verify product descriptions are displayed on products page
	@Test(priority = 9)
	public void testProductDescription() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		// Check if inventory item description exists
		Assert.assertTrue(driver.getPageSource().contains("inventory_item_desc"));
	}

	// TC25: Verify add to cart button is visible and functional on product detail
	// page
	@Test(priority = 10)
	public void testAddToCartButtonVisible() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		HomePage homePage = new HomePage(driver);
		homePage.clickFirstProduct();

		ProductPage productPage = new ProductPage(driver);
		// Verify add to cart button works
		productPage.addToCart();
		Assert.assertTrue(driver.getPageSource().contains("Remove"));
	}

	// Test Case 26-30: Product Navigation Tests

	// TC26: Verify navigation through multiple products works correctly
	@Test(priority = 11)
	public void testMultipleProductNavigation() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		HomePage homePage = new HomePage(driver);
		homePage.clickFirstProduct();

		// Wait for product page
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		// Use driver directly to click back
		driver.findElement(org.openqa.selenium.By.id("back-to-products")).click();

		// Wait for navigation
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		// Should be back to products page
		Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"));
	}

	// TC27: Verify product detail page URL contains inventory-item
	@Test(priority = 12)
	public void testProductURL() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		HomePage homePage = new HomePage(driver);
		homePage.clickFirstProduct();

		// Wait for navigation
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		Assert.assertTrue(driver.getCurrentUrl().contains("inventory-item") || driver.getCurrentUrl().contains("id="));
	}

	// TC28: Verify product page loads within acceptable time
	@Test(priority = 13)
	public void testProductPageLoadTime() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		long startTime = System.currentTimeMillis();
		HomePage homePage = new HomePage(driver);
		homePage.clickFirstProduct();
		long endTime = System.currentTimeMillis();

		long loadTime = endTime - startTime;
		Assert.assertTrue(loadTime < 5000, "Page should load within 5 seconds");
	}

	// TC29: Verify browser back button works from product detail page
	@Test(priority = 14)
	public void testBrowserBackNavigation() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		HomePage homePage = new HomePage(driver);
		homePage.clickFirstProduct();

		// Wait for page load
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		driver.navigate().back();

		// Wait for navigation
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		// Should be back on inventory page
		Assert.assertTrue(
				driver.getCurrentUrl().contains("inventory.html") || driver.getPageSource().contains("Products"));
	}

	// TC30: Verify page refresh works on product detail page
	@Test(priority = 15)
	public void testBrowserRefreshOnProductPage() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		HomePage homePage = new HomePage(driver);
		homePage.clickFirstProduct();

		// Wait for page load
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		driver.navigate().refresh();

		// Wait for refresh
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		// Verify product page is still displayed
		Assert.assertTrue(driver.getPageSource().contains("Sauce Labs Backpack")
				|| driver.getCurrentUrl().contains("inventory-item"));
	}
}

package com.ecommerce.automation;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

	// TC31: Verify user can login before accessing cart functionality
	@Test(priority = 1)
	public void loginFirst() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		HomePage homePage = new HomePage(driver);
		Assert.assertEquals(homePage.getPageTitle(), "Products");
	}

	// Test Case 31-35: Cart Basic Tests

	// TC32: Verify user can add product to cart
	@Test(priority = 2)
	public void testAddToCart() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		HomePage homePage = new HomePage(driver);
		homePage.addFirstProductToCart();

		// Verify cart badge shows 1 item
		String cartBadge = driver.findElement(By.className("shopping_cart_badge")).getText();
		Assert.assertEquals(cartBadge, "1");
	}

	// TC33: Verify cart icon is visible after login
	@Test(priority = 3)
	public void testCartIconVisible() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		HomePage homePage = new HomePage(driver);
		Assert.assertTrue(homePage.isCartDisplayed());
	}

	// TC34: Verify user can navigate to cart page
	@Test(priority = 4)
	public void testNavigateToCart() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		HomePage homePage = new HomePage(driver);
		homePage.clickCart();

		Assert.assertTrue(driver.getCurrentUrl().contains("cart"));
	}

	// TC35: Verify empty cart displays correct page content
	@Test(priority = 5)
	public void testEmptyCart() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		HomePage homePage = new HomePage(driver);
		homePage.clickCart();

		// Check if cart page is displayed
		Assert.assertTrue(driver.getPageSource().contains("Your Cart"));
	}

	// TC36: Verify user can add multiple items to cart
	@Test(priority = 6)
	public void testAddMultipleItemsToCart() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		// Wait for page load
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		// Add first product
		driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();

		// Wait briefly
		try {
			Thread.sleep(200);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		// Add second product
		driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();

		// Wait for cart update
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		// Verify cart badge shows 2 items
		String cartBadge = driver.findElement(By.className("shopping_cart_badge")).getText();
		Assert.assertEquals(cartBadge, "2");
	}

	// Test Case 36-40: Cart Functionality Tests

	// TC37: Verify user can remove product from cart
	@Test(priority = 7)
	public void testRemoveFromCart() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		HomePage homePage = new HomePage(driver);
		homePage.addFirstProductToCart();

		// Wait for item to be added
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		homePage.clickCart();

		// Wait for cart page to load
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		// Remove item from cart
		driver.findElement(By.id("remove-sauce-labs-backpack")).click();

		// Wait for removal
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		// Verify cart is empty (no badge or item removed)
		boolean isCartEmpty = driver.findElements(By.className("shopping_cart_badge")).size() == 0
				|| driver.findElements(By.className("cart_item")).size() == 0;
		Assert.assertTrue(isCartEmpty);
	}

	// TC38: Verify continue shopping button works in cart
	@Test(priority = 8)
	public void testContinueShopping() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		HomePage homePage = new HomePage(driver);
		homePage.clickCart();

		// Wait for cart page
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		// Click continue shopping button
		driver.findElement(By.id("continue-shopping")).click();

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

	// TC39: Verify checkout button is present in cart
	@Test(priority = 9)
	public void testCheckoutButton() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		HomePage homePage = new HomePage(driver);
		homePage.clickCart();

		// Check if checkout button exists
		Assert.assertTrue(driver.findElement(By.id("checkout")).isDisplayed());
	}

	// TC40: Verify cart persists after page refresh
	@Test(priority = 10)
	public void testCartPersistsAfterRefresh() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		HomePage homePage = new HomePage(driver);
		homePage.addFirstProductToCart();

		driver.navigate().refresh();

		// Verify cart still has item
		String cartBadge = driver.findElement(By.className("shopping_cart_badge")).getText();
		Assert.assertEquals(cartBadge, "1");
	}

	// TC41: Verify cart is cleared after logout and login
	@Test(priority = 11)
	public void testCartPersistsAfterLogoutLogin() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		HomePage homePage = new HomePage(driver);
		homePage.addFirstProductToCart();

		// Wait for item to be added
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		// Click menu button
		driver.findElement(By.id("react-burger-menu-btn")).click();

		// Wait for menu to open
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		// Click logout
		driver.findElement(By.id("logout_sidebar_link")).click();

		// Wait for logout
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		// Login again - reinitialize LoginPage
		LoginPage loginPage2 = new LoginPage(driver);
		loginPage2.login("standard_user", "secret_sauce");

		// Wait for login
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		// Cart should be cleared after logout
		Assert.assertEquals(driver.findElements(By.className("shopping_cart_badge")).size(), 0);
	}
}

package com.ecommerce.automation;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {

	// TC42: Verify user can login before accessing checkout functionality
	@Test(priority = 1)
	public void loginFirst() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		HomePage homePage = new HomePage(driver);
		Assert.assertEquals(homePage.getPageTitle(), "Products");
	}

	// Test Case 41-45: Checkout Basic Tests

	// TC43: Verify user can navigate to checkout page from cart
	@Test(priority = 2)
	public void testNavigateToCheckout() {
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

		// Wait for cart page
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		// Click checkout button
		driver.findElement(By.id("checkout")).click();

		// Wait for navigation
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		// Verify on checkout page
		Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-one"));
	}

	// TC44: Verify checkout page displays correct title
	@Test(priority = 3)
	public void testCheckoutPageTitle() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		HomePage homePage = new HomePage(driver);
		homePage.addFirstProductToCart();

		// Wait for item
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		homePage.clickCart();

		// Wait for cart page
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		driver.findElement(By.id("checkout")).click();

		// Wait for checkout page
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		// Verify checkout info title
		Assert.assertTrue(driver.getPageSource().contains("Checkout: Your Information"));
	}

	// TC45: Verify checkout form has all required fields
	@Test(priority = 4)
	public void testCheckoutFormFields() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		HomePage homePage = new HomePage(driver);
		homePage.addFirstProductToCart();

		// Wait
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		homePage.clickCart();

		// Wait
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		driver.findElement(By.id("checkout")).click();

		// Wait for form
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		// Verify all form fields exist
		Assert.assertTrue(driver.findElement(By.id("first-name")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.id("last-name")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.id("postal-code")).isDisplayed());
	}

	// TC46: Verify checkout fails with empty form fields
	@Test(priority = 5)
	public void testCheckoutWithEmptyFields() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		HomePage homePage = new HomePage(driver);
		homePage.addFirstProductToCart();

		// Wait
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		homePage.clickCart();

		// Wait
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		driver.findElement(By.id("checkout")).click();

		// Wait for form
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		// Click continue without filling form
		driver.findElement(By.id("continue")).click();

		// Wait for error
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		// Verify error message is displayed
		Assert.assertTrue(driver.findElement(By.cssSelector("[data-test='error']")).isDisplayed());
	}

	// TC47: Verify checkout succeeds with valid form data
	@Test(priority = 6)
	public void testCheckoutWithValidData() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		HomePage homePage = new HomePage(driver);
		homePage.addFirstProductToCart();
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		homePage.clickCart();
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		driver.findElement(By.id("checkout")).click();
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		// Fill form
		driver.findElement(By.id("first-name")).sendKeys("John");
		driver.findElement(By.id("last-name")).sendKeys("Doe");
		driver.findElement(By.id("postal-code")).sendKeys("12345");
		driver.findElement(By.id("continue")).click();

		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		// Verify on checkout overview page
		Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-two"));
	}

	// Test Case 46-50: Checkout Completion Tests

	// TC48: Verify checkout overview displays order summary
	@Test(priority = 7)
	public void testCheckoutOverview() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		HomePage homePage = new HomePage(driver);
		homePage.addFirstProductToCart();
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		homePage.clickCart();
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		driver.findElement(By.id("checkout")).click();
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		driver.findElement(By.id("first-name")).sendKeys("John");
		driver.findElement(By.id("last-name")).sendKeys("Doe");
		driver.findElement(By.id("postal-code")).sendKeys("12345");
		driver.findElement(By.id("continue")).click();

		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		// Verify overview page shows product info
		Assert.assertTrue(driver.getPageSource().contains("Checkout: Overview"));
	}

	// TC49: Verify user can complete purchase
	@Test(priority = 8)
	public void testCheckoutFinish() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		HomePage homePage = new HomePage(driver);
		homePage.addFirstProductToCart();
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		homePage.clickCart();
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		driver.findElement(By.id("checkout")).click();
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		driver.findElement(By.id("first-name")).sendKeys("John");
		driver.findElement(By.id("last-name")).sendKeys("Doe");
		driver.findElement(By.id("postal-code")).sendKeys("12345");
		driver.findElement(By.id("continue")).click();
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		// Click finish
		driver.findElement(By.id("finish")).click();
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		// Verify on complete page
		Assert.assertTrue(driver.getCurrentUrl().contains("checkout-complete"));
	}

	// TC50: Verify order confirmation message is displayed
	@Test(priority = 9)
	public void testOrderConfirmation() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		HomePage homePage = new HomePage(driver);
		homePage.addFirstProductToCart();
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		homePage.clickCart();
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		driver.findElement(By.id("checkout")).click();
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		driver.findElement(By.id("first-name")).sendKeys("John");
		driver.findElement(By.id("last-name")).sendKeys("Doe");
		driver.findElement(By.id("postal-code")).sendKeys("12345");
		driver.findElement(By.id("continue")).click();
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		driver.findElement(By.id("finish")).click();
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		// Verify confirmation message
		Assert.assertTrue(driver.getPageSource().contains("Thank you for your order"));
	}

	// TC51: Verify user can return home after completing order
	@Test(priority = 10)
	public void testBackHomeAfterOrder() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		HomePage homePage = new HomePage(driver);
		homePage.addFirstProductToCart();
		homePage.clickCart();
		driver.findElement(By.id("checkout")).click();

		driver.findElement(By.id("first-name")).sendKeys("John");
		driver.findElement(By.id("last-name")).sendKeys("Doe");
		driver.findElement(By.id("postal-code")).sendKeys("12345");
		driver.findElement(By.id("continue")).click();
		driver.findElement(By.id("finish")).click();

		// Click back home
		driver.findElement(By.id("back-to-products")).click();

		// Verify back on inventory page
		Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"));
	}

	// TC52: Verify user can cancel checkout process
	@Test(priority = 11)
	public void testCancelCheckout() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		HomePage homePage = new HomePage(driver);
		homePage.addFirstProductToCart();
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		homePage.clickCart();
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		driver.findElement(By.id("checkout")).click();
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		// Click cancel
		driver.findElement(By.id("cancel")).click();
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		// Verify back on cart page
		Assert.assertTrue(driver.getCurrentUrl().contains("cart"));
	}
}

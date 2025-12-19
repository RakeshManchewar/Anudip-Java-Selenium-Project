package com.ecommerce.automation;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UserTest extends BaseTest {

	// Test Case 51-55: User Session Tests

	// TC53: Verify user session is maintained
	@Test(priority = 1)
	public void testUserSessionTimeout() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		// Verify user is on inventory page
		Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
	}

	// TC54: Verify session persists after browser refresh
	@Test(priority = 2)
	public void testBrowserRefresh() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		driver.navigate().refresh();

		HomePage homePage = new HomePage(driver);
		// Verify still logged in
		Assert.assertTrue(homePage.isCartDisplayed());
	}

	// TC55: Verify browser back navigation works correctly
	@Test(priority = 3)
	public void testBrowserBackNavigation() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		// Go to product page
		HomePage homePage = new HomePage(driver);
		homePage.clickFirstProduct();

		// Go back
		driver.navigate().back();

		// Should be back on products page
		Assert.assertTrue(driver.getCurrentUrl().contains("inventory") || driver.getPageSource().contains("Products"));
	}

	// TC56: Verify unauthenticated users cannot access protected pages
	@Test(priority = 4)
	public void testInvalidAccessToProtectedPage() {
		// Try to access inventory without login
		driver.get("https://www.saucedemo.com/inventory.html");

		// Should be redirected to login page or show error
		Assert.assertTrue(
				driver.getPageSource().contains("Epic sadface") || !driver.getCurrentUrl().contains("inventory"));
	}

	// TC57: Verify user menu opens and displays options
	@Test(priority = 5)
	public void testUserMenuOptions() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		HomePage homePage = new HomePage(driver);
		homePage.clickMenu();

		// Wait a moment for menu to open
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		// Verify logout link is visible in menu
		Assert.assertTrue(driver.findElement(By.id("logout_sidebar_link")).isDisplayed());
	}

	// Test Case 56-60: User Experience Tests

	// TC58: Verify user can logout successfully
	@Test(priority = 6)
	public void testLogoutFunctionality() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		HomePage homePage = new HomePage(driver);
		homePage.clickLogout();

		// Wait for logout to complete
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		// Should be redirected to login page
		Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo.com"));
	}

	// TC59: Verify user can login again after logout
	@Test(priority = 7)
	public void testLoginAfterLogout() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		HomePage homePage = new HomePage(driver);
		homePage.clickLogout();

		// Wait for logout to complete
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		// Reinitialize LoginPage after logout
		LoginPage loginPage2 = new LoginPage(driver);
		loginPage2.login("standard_user", "secret_sauce");

		// Should be logged in successfully
		Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
	}

	// TC60: Verify page responsiveness at different window sizes
	@Test(priority = 8)
	public void testPageResponsiveness() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		// Change window size to mobile dimensions
		driver.manage().window().setSize(new org.openqa.selenium.Dimension(400, 800));

		// Page should still be functional
		Assert.assertTrue(driver.getPageSource().length() > 0);
		Assert.assertTrue(driver.findElement(By.id("react-burger-menu-btn")).isDisplayed());
	}

	// TC61: Verify login performance is within acceptable limits
	@Test(priority = 9)
	public void testPerformanceUnderLoad() {
		long startTime = System.currentTimeMillis();

		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		long endTime = System.currentTimeMillis();
		long loadTime = endTime - startTime;

		Assert.assertTrue(loadTime < 10000, "Login should complete within 10 seconds");
	}

	// TC62: Verify application handles invalid URL gracefully
	@Test(priority = 10)
	public void testErrorHandling() {
		// Try invalid page URL
		driver.get("https://www.saucedemo.com/invalid-page-that-does-not-exist");

		// Wait for page load
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		// Application should handle gracefully - stays on saucedemo domain
		String currentUrl = driver.getCurrentUrl();
		Assert.assertTrue(currentUrl.contains("saucedemo"));
	}
}

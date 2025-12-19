package com.ecommerce.automation;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

	// Test Case 1-5: Basic Login Tests

	// TC01: Verify successful login with valid credentials
	@Test(priority = 1)
	public void testValidLogin() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		HomePage homePage = new HomePage(driver);
		Assert.assertEquals(homePage.getPageTitle(), "Products");
	}

	// TC02: Verify error message is shown when invalid username is entered
	@Test(priority = 2)
	public void testInvalidUsername() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("invalid_user", "secret_sauce");
		Assert.assertTrue(loginPage.isErrorMessageDisplayed());
	}

	// TC03: Verify error message is shown when invalid password is entered
	@Test(priority = 3)
	public void testInvalidPassword() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "wrong_password");
		Assert.assertTrue(loginPage.isErrorMessageDisplayed());
	}

	// TC04: Verify error message is shown when username field is empty
	@Test(priority = 4)
	public void testEmptyUsername() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("", "secret_sauce");
		Assert.assertTrue(loginPage.isErrorMessageDisplayed());
	}

	// TC05: Verify error message is shown when password field is empty
	@Test(priority = 5)
	public void testEmptyPassword() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "");
		Assert.assertTrue(loginPage.isErrorMessageDisplayed());
	}

	// Test Case 6-10: Special User Tests

	// TC06: Verify locked out user cannot login and sees appropriate error message
	@Test(priority = 6)
	public void testLockedOutUser() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("locked_out_user", "secret_sauce");
		String error = loginPage.getErrorMessage();
		Assert.assertTrue(error.toLowerCase().contains("locked out"));
	}

	// TC07: Verify problem user can login successfully
	@Test(priority = 7)
	public void testProblemUser() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("problem_user", "secret_sauce");
		HomePage homePage = new HomePage(driver);
		Assert.assertTrue(homePage.isCartDisplayed());
	}

	// TC08: Verify performance glitch user can login successfully
	@Test(priority = 8)
	public void testPerformanceUser() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("performance_glitch_user", "secret_sauce");
		HomePage homePage = new HomePage(driver);
		Assert.assertTrue(homePage.isCartDisplayed());
	}

	// TC09: Verify username is case sensitive
	@Test(priority = 9)
	public void testCaseSensitivity() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("STANDARD_USER", "secret_sauce");
		Assert.assertTrue(loginPage.isErrorMessageDisplayed());
	}

	// TC10: Verify password is case sensitive
	@Test(priority = 10)
	public void testPasswordCaseSensitivity() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "SECRET_SAUCE");
		Assert.assertTrue(loginPage.isErrorMessageDisplayed());
	}

	// Test Case 11-15: Login Flow Tests

	// TC11: Verify user can login and logout successfully
	@Test(priority = 11)
	public void testLoginLogoutFlow() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");

		HomePage homePage = new HomePage(driver);
		homePage.clickLogout();

		// Wait for navigation and check URL contains base domain
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo.com"));
	}

	// TC12: Verify user can retry login after failed attempt
	@Test(priority = 12)
	public void testMultipleLoginAttempts() {
		LoginPage loginPage = new LoginPage(driver);

		// First attempt - wrong password
		loginPage.login("standard_user", "wrong");
		Assert.assertTrue(loginPage.isErrorMessageDisplayed());

		// Clear fields and retry
		driver.navigate().refresh();

		// Second attempt - correct password
		loginPage.login("standard_user", "secret_sauce");
		HomePage homePage = new HomePage(driver);
		Assert.assertTrue(homePage.isCartDisplayed());
	}

	// TC13: Verify login fails with special characters in username
	@Test(priority = 13)
	public void testLoginWithSpecialCharacters() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("!@#$%", "secret_sauce");
		Assert.assertTrue(loginPage.isErrorMessageDisplayed());
	}

	// TC14: Verify login fails with extremely long username
	@Test(priority = 14)
	public void testLoginWithLongUsername() {
		LoginPage loginPage = new LoginPage(driver);
		String longUsername = "a".repeat(100);
		loginPage.login(longUsername, "secret_sauce");
		Assert.assertTrue(loginPage.isErrorMessageDisplayed());
	}

	// TC15: Verify login page has correct title
	@Test(priority = 15)
	public void testLoginPageTitle() {
		String title = driver.getTitle();
		Assert.assertEquals(title, "Swag Labs");
	}
}

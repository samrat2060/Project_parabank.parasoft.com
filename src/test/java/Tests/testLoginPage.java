package Tests;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import BaseClass.BrowserOpen;
import Pages.LoginPage;

public class testLoginPage extends BrowserOpen {

	LoginPage loginPage = null;

	@Test
	public void LoginTest() {
		loginPage = new LoginPage(driver);
		loginPage.setUserName("Test");
		loginPage.setPassword("test123");
	}

}

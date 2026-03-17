package Tests;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import BaseClass.BrowserOpen;
import Pages.LoginPage;

public class testLoginPage extends BrowserOpen {

	LoginPage loginPage = null;

	@Test
	public void LoginTest() {
		SoftAssert alt=new SoftAssert();
		
		loginPage = new LoginPage(driver);
		loginPage.setUserName("Test");
		loginPage.setPassword("test123");
		loginPage.ClickLoginButton();
		String error=loginPage.LoginError();
		System.out.println(error);
		alt.assertEquals(error, "The username and password could not be verified.");		
		alt.assertAll("All Asset are passed");
	}

}

package Tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import BaseClass.BrowserOpen;
import Pages.registerPage;

public class testRegisterPage extends BrowserOpen {
	registerPage registerPage = null;

	@Test
	public void RegisterTest() {
		registerPage = new registerPage(driver);
		registerPage.setRegisterLink();

		String title = registerPage.setTitle();

		System.out.println(title);

		String expect = "Signing up is easy!";

		Assert.assertEquals(title, expect);

		registerPage.setFirstName("John");
		registerPage.setLastName("Test");
		registerPage.setAddress("sr.10");
		registerPage.setCity("Boca Raton");
		registerPage.setState("Alaska");
		registerPage.setZipCode("123456");
		registerPage.setPhone("9876543210");
		registerPage.setSSN("1234567890");
		registerPage.setUserName("JohnTest");
		registerPage.setPassword("johnTest123");
		registerPage.setConfirmPassword("johnTest123");

	}

}

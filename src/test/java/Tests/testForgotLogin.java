package Tests;

import org.testng.annotations.Test;

import BaseClass.BrowserOpen;
import Pages.ForgotPage;


public class testForgotLogin extends BrowserOpen{
	ForgotPage forgotPage=null;
	@Test
	public void ForgotLogin() {
		forgotPage=new ForgotPage(driver);
		
		forgotPage.link_ForgotPassword();
		forgotPage.setForgotFirstName("Samrat");
		forgotPage.setForgotLastName("Test");
		forgotPage.setForgotAddress("Mumbai");
		forgotPage.setForgotCity("Pune");
		forgotPage.setForgotState("Manarastra");
		forgotPage.setForgotZipCode("123456");
		forgotPage.setForgotSSN("34435345");
		forgotPage.clickMyLoginInfo();
	}
}

package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ForgotPage {
    // forgot page
	WebDriver driver;

	@FindBy(xpath = "//a[contains(text(),\"Forgot login info?\")]")
	private WebElement link_forgotLink;

	@FindBy(xpath = "//input[@name='firstName']")
	private WebElement text_ForgotFirstName;

	@FindBy(xpath = "//input[@name='lastName']")
	private WebElement text_ForgotLastName;

	@FindBy(xpath = "//input[@name='address.street']")
	private WebElement text_ForgotAddress;

	@FindBy(xpath = "//input[@name='address.city']")
	private WebElement text_ForgotCity;

	@FindBy(xpath = "//input[@name='address.state']")
	private WebElement text_ForgotState;

	@FindBy(xpath = "//input[@name='address.zipCode']")
	private WebElement text_ForgotZipCode;

	@FindBy(xpath = "//input[@name='ssn']")
	private WebElement text_ForgotSSN;

	@FindBy(xpath = "//input[@value='Find My Login Info']")
	private WebElement button_Find_My_Login;

	public ForgotPage(WebDriver driver) {
		this.driver = driver;

		PageFactory.initElements(driver, this);
	}

	public void link_ForgotPassword() {
		link_forgotLink.click();
	}

	public void setForgotFirstName(String ForgotFirstName) {
		text_ForgotFirstName.sendKeys(ForgotFirstName);
	}

	public void setForgotLastName(String ForgotLastName) {
		text_ForgotLastName.sendKeys(ForgotLastName);
	}

	public void setForgotAddress(String ForgotAddress) {
		text_ForgotAddress.sendKeys(ForgotAddress);
	}

	public void setForgotCity(String ForgotCity) {
		text_ForgotCity.sendKeys(ForgotCity);
	}

	public void setForgotState(String ForgotState) {
		text_ForgotState.sendKeys(ForgotState);
	}

	public void setForgotZipCode(String ForgotZipCode) {
		text_ForgotZipCode.sendKeys(ForgotZipCode);
	}

	public void setForgotSSN(String ForgotSSN) {
		text_ForgotSSN.sendKeys(ForgotSSN);
	}

	public void clickMyLoginInfo() {
		button_Find_My_Login.click();
	}
}

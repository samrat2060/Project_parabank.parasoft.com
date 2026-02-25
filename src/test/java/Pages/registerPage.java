package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class registerPage {
	
	WebDriver driver;
	
	@FindBy (xpath="//a[text()='Register']") private WebElement getRegisterLink;
	
	@FindBy (xpath="//input[@name='customer.firstName']") private WebElement getFirstName;
	
	@FindBy (xpath="//input[@name='customer.lastName']") private WebElement getLastName;
	
	@FindBy (xpath="//input[@name='customer.address.street']") private WebElement getAddress;
	
	@FindBy (xpath="//input[@name='customer.address.city']") private WebElement getCity;
	
	@FindBy (xpath="//input[@name='customer.address.state']") private WebElement getState;
	
	@FindBy (xpath="//input[@name='customer.address.zipCode']") private WebElement getZipCode;
	
	@FindBy (xpath="//input[@name='customer.phoneNumber']") private WebElement getPhone;
	
	@FindBy (xpath="//input[@name='customer.ssn']") private WebElement getSSN;
	
	@FindBy (xpath="//input[@name='customer.username']") private WebElement getUserName;
	
	@FindBy (xpath="//input[@name='customer.password']") private WebElement getPassword;
	
	@FindBy (xpath="//input[@name='repeatedPassword']") private WebElement getConfirmPassword;
	
	@FindBy (xpath="//h1[text()='Signing up is easy!']") private WebElement getRegistrationTitle;
	
	public registerPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	public void setRegisterLink() {
		getRegisterLink.click();
	}
	
	public void setFirstName(String FirstName) {
		getFirstName.sendKeys(FirstName);
	}
	
	public void setLastName(String LastName) {
		getLastName.sendKeys(LastName);
	}
	
	public void setAddress(String Address) {
		getAddress.sendKeys(Address);
	}
	public void setCity(String City) {
		getCity.sendKeys(City);
	}
	
	public void setState(String State) {
		getState.sendKeys(State);
	}
	public void setZipCode(String ZipCode) {
		getZipCode.sendKeys(ZipCode);
	}
	
	public void setPhone(String Phone) {
		getPhone.sendKeys(Phone);
	}
	
	public void setSSN(String SSN) {
		getSSN.sendKeys(SSN);
	}
	
	public void setUserName(String UserName) {
		getUserName.sendKeys(UserName);
	}
	
	public void setPassword(String Password) {
		getPassword.sendKeys(Password);
	}
	
	public void setConfirmPassword(String CPassword) {
		getConfirmPassword.sendKeys(CPassword);
	}
	
	public String setTitle() {
		return getRegistrationTitle.getText();
	}
}

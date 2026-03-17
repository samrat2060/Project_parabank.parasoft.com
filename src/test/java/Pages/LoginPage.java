package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	WebDriver driver;
	
	@FindBy (xpath="//input[@name='username']") private WebElement getUserName;
	
	@FindBy (xpath="//input[@name='password']") private WebElement getPassword;
	
	@FindBy (xpath="//input[@value='Log In']") private WebElement ClickLogin;
	
	@FindBy (xpath="//p[contains(text(),'The username and password could not be verified.')]") private WebElement LoginErrorMessage;
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	public void setUserName(String Username) {
		getUserName.sendKeys(Username);
	}
	
	public void setPassword(String password) {
		getPassword.sendKeys(password);
	}
	
	public void ClickLoginButton() {
		ClickLogin.click();
	}
	
	public String LoginError() {
		return LoginErrorMessage.getText();
	}

}

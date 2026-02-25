package BaseClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BrowserOpen {
	
	
	protected WebDriver driver;

	@BeforeMethod
	@Parameters("browser")
	public void setUp(String browser) {

		if (browser.equalsIgnoreCase("chrome")) {
			System.setProperty("webdriver.chrome.driver",
					"D:\\browser\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");

			driver = new ChromeDriver();
		} else if (browser.equalsIgnoreCase("edge")) {
			System.setProperty("webdriver.edge.driver", "D:\\browser\\edgedriver_win64 (1)\\msedgedriver.exe");

			driver = new EdgeDriver();
		} else if (browser.equalsIgnoreCase("firefox")) {

			WebDriverManager.firefoxdriver().setup(); // auto driver management
			driver = new FirefoxDriver();
		}

		driver.get("https://parabank.parasoft.com/parabank/index.htm");

		driver.manage().window().maximize();

	}
	
	@AfterClass
	public void tearDown() {
		if(driver!= null) {
			driver.quit();
		}
	}

}

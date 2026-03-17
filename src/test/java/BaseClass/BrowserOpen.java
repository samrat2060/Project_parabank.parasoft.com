package BaseClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.*;


import io.github.bonigarcia.wdm.WebDriverManager;

public class BrowserOpen {
	
	
	public static WebDriver driver;

	@BeforeMethod
	@Parameters("browser")
	public void setUp(@Optional("chrome") String browser) {

		if (browser.equalsIgnoreCase("chrome")) {
			System.setProperty("webdriver.chrome.driver",
					"D:\\browser\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
			
//			WebDriverManager.chromedriver();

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

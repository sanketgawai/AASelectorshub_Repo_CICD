package testComponant;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import pomClasses.HomePage;

public class BaseTest {

	// protected so child classes can access it
    protected WebDriver driver;

    public WebDriver initializeDriver() throws IOException
    {
        String browserName = getProperties("browserName");

        if(browserName.equalsIgnoreCase("chrome"))
        {
            WebDriverManager.chromedriver().setup();

            ChromeOptions options = new ChromeOptions();

            options.addArguments("--disable-notifications");
            options.addArguments("--remote-allow-origins=*");
            options.addArguments("--start-maximized");

            driver = new ChromeDriver(options);
        }
        else if(browserName.equalsIgnoreCase("edge"))
        {
            WebDriverManager.edgedriver().setup();

            driver = new EdgeDriver();
        }
        else if(browserName.equalsIgnoreCase("firefox"))
        {
            WebDriverManager.firefoxdriver().setup();

            driver = new FirefoxDriver();
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));

        return driver;
    }

    public HomePage launchApplication() throws IOException
    {
        driver = initializeDriver();

        driver.get("https://selectorshub.com/");

        HomePage homePage = new HomePage(driver);

        return homePage;
    }

    public String getProperties(String key) throws IOException
    {
        Properties prop = new Properties();

        File file = new File(
                System.getProperty("user.dir")
                + "\\src\\test\\java\\testComponant\\global.properties");

        FileInputStream fis = new FileInputStream(file);

        prop.load(fis);

        return prop.getProperty(key);
    }
	
}

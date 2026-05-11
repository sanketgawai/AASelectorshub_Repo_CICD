package testClasses;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import java.util.List;
public class Temp2 {

	public static void main(String[] args) {
		

		  WebDriverManager.chromedriver().setup();
	        WebDriver driver = new ChromeDriver();

	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        driver.get("https://selectorshub.com/xpath-practice-page/");

	        // Get all rows
	        List<WebElement> rows = driver.findElements(
	                By.xpath("//table[@id='tablepress-1']//tbody/tr")
	        );

	        for (WebElement row : rows) {

	            // Get OS (2nd column)
	            String os = row.findElement(By.xpath("td[2]")).getText();

	            // Check condition
	            if (os.equalsIgnoreCase("Windows")) {

	                // Get country (5th column)
	                String country = row.findElement(By.xpath("td[5]")).getText();

	                System.out.println(country);
	            }
	        }

		
		
	}
}

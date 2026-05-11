package testClasses;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TempUploadFile {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		driver.get("https://selectorshub.com/xpath-practice-page/");//https://selectorshub.com/xpath-practice-page/
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		
		WebElement fileUpload = driver.findElement(By.xpath("//input[@id='myFile']"));
	    WebElement uploadInput = wait.until(ExpectedConditions.visibilityOf(fileUpload));
	    uploadInput.sendKeys("C:\\Users\\sanke\\OneDrive\\Desktop\\Data Driven Excel and json and csv\\Upload File in Web\\uploadByMe.txt");
		
//		WebElement fileUpload = driver.findElement(By.xpath("//input[@id='myFile']"));
//	    wait.until(ExpectedConditions.visibilityOf(fileUpload));
//	    fileUpload.sendKeys("C:\\Users\\sanke\\OneDrive\\Desktop\\Data Driven Excel and json and csv\\Upload File in Web\\uploadByMe.txt");
	    
	    
	    
	}
}

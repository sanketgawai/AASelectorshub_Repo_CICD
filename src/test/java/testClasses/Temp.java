package testClasses;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;
import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Temp {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		driver.get("https://selectorshub.com/");//https://selectorshub.com/xpath-practice-page/
		
		WebElement practicalPage = driver.findElement(By.xpath("//span[normalize-space()='Practice Page']/parent::a"));
//		Actions act = new Actions(driver);
//		act.keyDown(Keys.CONTROL).click(practicalPage).keyUp(Keys.CONTROL).perform();		
//		ArrayList<String> addr = new ArrayList<String>();
//		driver.switchTo().window(addr.get(1));
		practicalPage.click();
		System.out.println(driver.getCurrentUrl());
		
		
		
	}
}

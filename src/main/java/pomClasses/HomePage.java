package pomClasses;

import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.Utils;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage extends Utils{

	WebDriver driver;
	
	public HomePage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(xpath="//span[normalize-space()='Practice Page']/parent::a")
	private WebElement practicalPage;
	
	@FindBy(xpath="//span[normalize-space(.)='Pro Plans']")
	private WebElement proPlan;
	
	
	public void goToPracticalPage()
	{
//		Set<String> oldWindows = driver.getWindowHandles();  // capture BEFORE click
//		clickOnAndOpenInAnotherTabUsingKey(practicalPage);
//		switchToNewWindow(oldWindows);
		
		waitForElementToAppearUsingWebElement(practicalPage);
		practicalPage.click();
	}
	
}

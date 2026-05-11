package pomClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.Utils;

public class PracticePage extends Utils {

	WebDriver driver;
	
	public PracticePage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//label[text()='User Email']/following::input[@name='email'][1]")
	private WebElement userEmail;

	// Password
	@FindBy(xpath = "//input[@id='pass']")
	private WebElement password;

	// Company
	@FindBy(xpath = "//input[@name='company']")
	private WebElement company;

	// Mobile Number
	@FindBy(xpath = "//input[@name='mobile number']")
	private WebElement mobileNumber;

	// Country
	@FindBy(xpath = "//label[contains(text(),'Country')]/input")
	private WebElement country;

	// Submit Button
	@FindBy(xpath = "//button[text()='Submit']")
	private WebElement submitButton;


	public void fillDummyForm(String eml,String pas,String compny, String mob,String contry)
	{
		waitForElementToAppearUsingWebElement(userEmail);
		userEmail.sendKeys(eml);
		password.sendKeys(pas);
		company.sendKeys(compny);
		mobileNumber.sendKeys(mob);
		country.sendKeys(contry);
		
		submitButton.click();
	}
	
	

}

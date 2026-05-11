package testClasses;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pomClasses.HomePage;
import pomClasses.PracticePage;
import testComponant.BaseTest;



public class PracticePageTest extends BaseTest {

	 PracticePage practicePage;
	    HomePage homePage;

	    @Test(enabled = false)
	    public void verifyUserOnPracticePage() throws IOException
	    {
	        homePage = launchApplication();

	        homePage.goToPracticalPage();

	        Assert.assertEquals(
	                driver.getCurrentUrl(),
	                "https://selectorshub.com/xpath-practice-page/");
	    }

	    @Test
	    public void fillDummyFormInPracticePage() throws IOException
	    {
	        homePage = launchApplication();

	        homePage.goToPracticalPage();

	        practicePage = new PracticePage(driver);

	        practicePage.fillDummyForm(
	                "john.doe@example.com",
	                "John@123",
	                "TechNova Solutions",
	                "9876543210",
	                "India");
	    }



}


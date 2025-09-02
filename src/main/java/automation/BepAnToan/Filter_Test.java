package automation.BepAnToan;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import automation.common.CT_Common;
import automation.common.CommonBase;

public class Filter_Test extends CommonBase {
	WebDriver driver;

	@BeforeMethod
	public void openChrome() {
		driver = initChromeDriver(CT_Common.webURL_BepAnToan);
	}

	@Test
	public void FilterProduct_Test() {
		HomePage homePage = new HomePage(driver);
		homePage.FilterProduct_Page();
	}
	
	@AfterMethod
	public void CloseBrowser() {
		pause(3000);
		quitDriver(driver);
	}

}

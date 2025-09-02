package automation.testsuite;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import automation.PageLocation.HomePageTiki;
import automation.common.CT_Common;
import automation.common.CommonBase;

public class SearchItem_Test extends CommonBase {
	WebDriver driver;

	@BeforeClass
	public void openBrowser() {
		driver = initChromeDriver(CT_Common.webURL);
	}

	@Test
	public void SelectItem_Test() {
		HomePageTiki homePageTiki = new HomePageTiki(driver);
		homePageTiki.searchKey("Iphone 13");
		homePageTiki.SelectItem_Page();
	}

	@AfterMethod
	public void closeBrowser() {
		pause(4000);
		quitDriver(driver);
	}
}

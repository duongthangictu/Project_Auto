package automation.testsuite;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import automation.PageLocation.DetailProduct;
import automation.PageLocation.HomePageTiki;
import automation.common.CT_Common;
import automation.common.CommonBase;

public class DetailBuy_Test extends CommonBase {
	WebDriver driver;

	@BeforeMethod
	public void openBrowser() {
		driver = initChromeDriver(CT_Common.webURL);
	}

	SearchItem_Test tiKi_Test = new SearchItem_Test();

	@Test(priority = 1)
	public void MuaNgay() {
		HomePageTiki homePageTiki = new HomePageTiki(driver);
		homePageTiki.searchKey("Iphone 13");
		homePageTiki.SelectItem_Page();
		DetailProduct detailProduct = new DetailProduct(driver);
		detailProduct.selectBuy_MuaNgay();
	}

	@Test(priority = 3)
	public void ThemVaoGio() {
		HomePageTiki homePageTiki = new HomePageTiki(driver);
		homePageTiki.searchKey("Iphone 13");
		homePageTiki.SelectItem_Page();
		DetailProduct detailProduct = new DetailProduct(driver);
		detailProduct.selectBuy_ThemVaoGio();
	}

	@Test(priority = 2)
	public void MuaTraGop() {
		HomePageTiki homePageTiki = new HomePageTiki(driver);
		homePageTiki.searchKey("Iphone 13");
		homePageTiki.SelectItem_Page();
		DetailProduct detailProduct = new DetailProduct(driver);
		detailProduct.selectBuy_MuaTraGop();
	}

	@AfterMethod
	public void closeBrowser() {
		pause(3000);
		quitDriver(driver);
	}
}

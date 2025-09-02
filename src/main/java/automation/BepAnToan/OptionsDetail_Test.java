package automation.BepAnToan;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import automation.common.CT_Common;
import automation.common.CommonBase;

public class OptionsDetail_Test extends CommonBase {
	WebDriver driver;

	@BeforeMethod
	public void openChrome() {
		driver = initChromeDriver(CT_Common.webURL_BepAnToan);
	}

	@Test
	public void KhaoSat_Test() {
		HomePage homePage = new HomePage(driver);
		homePage.FilterProduct_Page();
		OptionsDetail_Page options = new OptionsDetail_Page(driver);
		options.KhaoSat();
		pause(3000);
		OrderDetails_Page order = new OrderDetails_Page(driver);
		order.Order_NhanTuVan("Nguyen Thanh", "0987654321", "Ha Noi", "Giao hang tan nha");
	}

	@Test
	public void MuaNgay_Test() {
		HomePage homePage = new HomePage(driver);
		homePage.FilterProduct_Page();
		OptionsDetail_Page options = new OptionsDetail_Page(driver);
		options.MuaNgay();
		pause(3000);
		OrderDetails_Page order = new OrderDetails_Page(driver);
		order.Order("Duong ANh", "0987654321", "Ha Noi", "Giao hang tan nha");
	}

	@Test
	public void TongDaiTuVan_Test() {
		HomePage homePage = new HomePage(driver);
		homePage.FilterProduct_Page();
		OptionsDetail_Page options = new OptionsDetail_Page(driver);
		options.TongDaiTuVan();
	}

	@AfterMethod
	public void closeBrowser() {
		pause(2000);
		quitDriver(driver);
	}
}

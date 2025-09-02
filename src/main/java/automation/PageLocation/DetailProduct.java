package automation.PageLocation;

import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

import automation.common.CommonBase;

public class DetailProduct extends CommonBase {
	WebDriver driver;

	public DetailProduct(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//span[normalize-space()='Mua ngay']")
	public WebElement muaNgay;

	@FindBy(xpath = "//button[normalize-space()='Thêm vào giỏ']")
	private WebElement themVaoGio;

	@FindBy(xpath = "//div[normalize-space()='Mua trả góp - trả sau']")
	private WebElement muaTraGop;

	@FindBy(xpath = "//div[@data-view-id='pdp_main_select_configuration_item'][2]")
	private WebElement BlackColor;

	public void click(WebElement element) {
		org.openqa.selenium.support.ui.Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
				.withTimeout(20, TimeUnit.SECONDS).pollingEvery(2000, TimeUnit.MILLISECONDS)
				.ignoring(NoSuchElementException.class);
		wait.until(ExpectedConditions.elementToBeClickable(element));
		element.click();
	}

	public void selectBuy_MuaNgay() {
		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		click(BlackColor);
		click(muaNgay);
	}

	public void selectBuy_ThemVaoGio() {
		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		click(BlackColor);
		click(themVaoGio);
	}

	public void selectBuy_MuaTraGop() {
		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		click(BlackColor);
		click(muaTraGop);
	}
}

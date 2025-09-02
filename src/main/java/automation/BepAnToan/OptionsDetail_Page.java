package automation.BepAnToan;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

import automation.common.CommonBase;

public class OptionsDetail_Page extends CommonBase {
	private WebDriver driver;

	public OptionsDetail_Page(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "(//span[normalize-space()='khảo sát - tư vấn lắp đặt tại nhà'])[1]")
	private WebElement KhaoSat;

	@FindBy(xpath = "(//span[normalize-space()='Mua ngay'])[1]")
	private WebElement MuaNgay;

	@FindBy(xpath = "(//span[normalize-space()='Tổng đài tư vấn'])[1]")
	private WebElement TongDaiTuVan;

	public void click(WebElement element) {
		Wait<WebDriver> wait = new FluentWait<>(driver).withTimeout(20, TimeUnit.SECONDS) // timeout
				.pollingEvery(1000, TimeUnit.MILLISECONDS) // polling
				.ignoring(NoSuchElementException.class);
		wait.until(ExpectedConditions.elementToBeClickable(element));
		element.click();
	}

	public void KhaoSat() {
		pause(3000);
		// Click tại vị trí (1785, 560) trên màn hình
		Actions actions = new Actions(driver);
		actions.moveByOffset(1785, 560).click().build().perform();
		click(KhaoSat);
	}

	public void MuaNgay() {
		pause(3000);
		Actions actions = new Actions(driver);
		actions.moveByOffset(1785, 560).click().build().perform();
		click(MuaNgay);
	}

	public void TongDaiTuVan() {
		pause(3000);
		Actions actions = new Actions(driver);
		actions.moveByOffset(1785, 560).click().build().perform();
		click(TongDaiTuVan);
	}
}

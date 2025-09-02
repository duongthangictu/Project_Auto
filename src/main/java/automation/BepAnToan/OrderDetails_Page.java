package automation.BepAnToan;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

import automation.common.CommonBase;

public class OrderDetails_Page extends CommonBase {
	private WebDriver driver;

	public OrderDetails_Page(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//input[@placeholder='Nhập họ và tên']")
	private WebElement HoVaTen;

	@FindBy(xpath = "//input[@placeholder='Nhập số điện thoại']")
	private WebElement SDT;

	@FindBy(xpath = "(//span[normalize-space()='Địa chỉ'] / following::input)[1]")
	private WebElement DiaChi;

	@FindBy(xpath = "//textarea[@placeholder='Nhập lưu ý']")
	private WebElement LoiNhan;

	@FindBy(xpath = "//span[normalize-space()='Thanh toán']")
	private WebElement btnThanhToan;

	@FindBy(xpath = "(//span[normalize-space()='Nhận tư vấn'])[1]")
	private WebElement NhanTuVan;

	public void click(WebElement element) {
		Wait<WebDriver> wait = new FluentWait<>(driver).withTimeout(20, TimeUnit.SECONDS) // timeout
				.pollingEvery(2000, TimeUnit.MILLISECONDS) // polling
				.ignoring(NoSuchElementException.class);
		wait.until(ExpectedConditions.elementToBeClickable(element));
		element.click();
	}

	public void Order_NhanTuVan(String _hoVaTen, String _SDT, String _diaChi, String _loiNhan) {
		HoVaTen.sendKeys(_hoVaTen);
		SDT.sendKeys(_SDT);
		DiaChi.sendKeys(_diaChi);
		LoiNhan.sendKeys(_loiNhan);
		click(NhanTuVan);
	}

	public void Order(String _hoVaTen, String _SDT, String _diaChi, String _loiNhan) {
		HoVaTen.sendKeys(_hoVaTen);
		SDT.sendKeys(_SDT);
		DiaChi.sendKeys(_diaChi);
		LoiNhan.sendKeys(_loiNhan);
		click(btnThanhToan);
	}
}

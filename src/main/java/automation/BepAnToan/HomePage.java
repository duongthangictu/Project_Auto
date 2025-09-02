package automation.BepAnToan;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

import automation.common.CommonBase;

public class HomePage extends CommonBase {
	private WebDriver driver;

	public HomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "(//a[normalize-space()='Bếp Từ'])[2]")
	private WebElement BepTu;

	@FindBy(xpath = "((//div[@class='category-menus'])[2]/descendant::img)[1]")
	private WebElement HangSanXuat;

	@FindBy(xpath = "(((//div[@class='category-menus'])[3])/descendant::div)[5]")
	private WebElement MucGia;

	@FindBy(xpath = "((//div[@class='category-menus'])[5]/descendant::span)[1]")
	private WebElement SoBep;

	@FindBy(xpath = "((//div[@class='category-menus'])[6] / descendant::span)[1]")
	private WebElement PhanLoai;

	@FindBy(xpath = "((//div[@class='relative'])[4]/descendant::img)[1]")
	private WebElement FirstProduct;

	public void click(WebElement element) {
		Wait<WebDriver> wait = new FluentWait<>(driver).withTimeout(20, TimeUnit.SECONDS) // timeout
				.pollingEvery(1000, TimeUnit.MILLISECONDS) // polling
				.ignoring(NoSuchElementException.class);
		wait.until(ExpectedConditions.elementToBeClickable(element));
		element.click();
	}

	public void FilterProduct_Page() {
		click(BepTu);
		pause(2000);
		click(HangSanXuat);
		pause(2000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true)", MucGia);
		click(MucGia);
		click(SoBep);
		click(PhanLoai);
		js.executeScript("arguments[0].scrollIntoView(true)", HangSanXuat);
		pause(2000);
		click(FirstProduct);
		pause(2000);
	}
}

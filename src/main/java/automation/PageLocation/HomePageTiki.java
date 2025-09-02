package automation.PageLocation;

import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

import automation.common.CommonBase;

public class HomePageTiki extends CommonBase {
	private WebDriver driver;

	public HomePageTiki(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//input[@type='text']")
	private WebElement search;

	@FindBy(xpath = "((//picture[@class='webpimg-container'])[9]/ancestor::div)[8]")
	private WebElement firstItem;

	public void click(WebElement element) {
		org.openqa.selenium.support.ui.Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
				.withTimeout(20, TimeUnit.SECONDS).pollingEvery(2000, TimeUnit.MILLISECONDS)
				.ignoring(NoSuchElementException.class);
		wait.until(ExpectedConditions.elementToBeClickable(element));
		element.click();
	}

	public void searchKey(String _key) {
		search.sendKeys(_key);
		pause(1000);
		search.sendKeys(Keys.ENTER);
		pause(3000);
	}

	public void SelectItem_Page() {
		pause(3000);
		click(firstItem);
	}
}

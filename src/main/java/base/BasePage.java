package base;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage{

	protected WebDriver driver;
	protected WebDriverWait wait;
	protected Actions actions;

	public BasePage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.actions = new Actions(driver);
	}

//	Waits
	protected WebElement waitForVisibility(By locator) {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	protected WebElement waitForClickable(By locator) {
		return wait.until(ExpectedConditions.elementToBeClickable(locator));
	}

	protected List<WebElement> waitForAllVisible(By locator) {
		return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
	}

	protected Alert waitForAlert() {
		return wait.until(ExpectedConditions.alertIsPresent());
	}
	
	protected boolean waitForTitleContainText(String text) {
		return wait.until(ExpectedConditions.titleContains(text));
	}

	protected boolean waitForUrlContainText(String text) {
		return wait.until(ExpectedConditions.urlContains(text));
	}

	
	
	
//	Element Interactions
	protected void click(By locator)
	{
		waitForClickable(locator).click();
	}
	protected void sendKeys(By locator, String text)
	{
		WebElement element = waitForVisibility(locator);
		element.clear();
		element.sendKeys(text);
	}
	protected String getText(By locator)
	{
		return waitForVisibility(locator).getText();
	}
	protected boolean titleContainText(String text)
	{
		return waitForTitleContainText(text);
	}
	protected boolean isDisplayed(By locator)
	{
		try
		{
			return waitForVisibility(locator).isDisplayed();
		}
		catch(Exception e)
		{
			return false;
		}
	}
	
	
//	JavaScript Helpers
	protected void jsClick(By locator)
	{
		WebElement element = waitForVisibility(locator);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
	}
	
}

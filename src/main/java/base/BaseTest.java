package base;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.markuputils.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import io.github.bonigarcia.wdm.WebDriverManager;
import utils.ExtentReporterNG;
import utils.PageObjectManager;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.util.HashMap;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

public class BaseTest {

	protected static PageObjectManager pageObjectManager;
	public static ExtentReports extent;
	protected static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	protected static ThreadLocal<ExtentTest> logger = new ThreadLocal<>();
	protected static ThreadLocal<SoftAssert> softAssert = ThreadLocal.withInitial(SoftAssert::new);
	
	public static WebDriver getDriver() {
		return driver.get();
	}

	public static ExtentTest getLogger() {
		return logger.get();
	}

	public SoftAssert getSoftAssert() {
		return softAssert.get();
	}

	public static void initReports() {
		if (extent == null) {
			extent = ExtentReporterNG.getReportObjects();
		}
	}

	public void setLogger(ExtentTest test) {
		logger.set(test);
	}

	public void setDriver(WebDriver localDriver) {
		driver.set(localDriver);
	}

	public String getScreenshot(String testCaseName, WebDriver driver) throws IOException {
		if (driver == null)
			return null;

		String base64 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
		String folderPath = System.getProperty("user.dir") + "//screenshots//";
		new File(folderPath).mkdirs();
		String filePath = folderPath + testCaseName + "_" + System.currentTimeMillis() + ".png";

		byte[] data = java.util.Base64.getDecoder().decode(base64);
		FileOutputStream fos = new FileOutputStream(filePath);
		fos.write(data);
		fos.close();

		return filePath;
	}

	public WebDriver setupDriver(String browser, String runOn) throws Exception {
		WebDriver driver = null;
		URL gridUrl = new URI("http://192.168.0.103:4444").toURL();

		if (browser.equalsIgnoreCase("chrome")) {
			ChromeOptions chrome = new ChromeOptions();
			HashMap<String, Object> prefs = new HashMap<>();
			prefs.put("profile.default_content_setting_values.notifications", 2);
			prefs.put("profile.default_content_setting_values.geolocation", 2);
			prefs.put("download.default_directory", "C:\\downloads");
			chrome.setExperimentalOption("prefs", prefs);
			chrome.addArguments("--start-maximized");
			chrome.setAcceptInsecureCerts(true);

			driver = runOn.equalsIgnoreCase("grid") ? new RemoteWebDriver(gridUrl, chrome) : new ChromeDriver(chrome);
		}

		else if (browser.equalsIgnoreCase("firefox")) {
			FirefoxOptions ff = new FirefoxOptions();
			ff.addPreference("dom.webnotifications.enabled", false);
			ff.addPreference("geo.enabled", false);
			ff.addPreference("browser.download.dir", "C:\\downloads");
			ff.addPreference("browser.download.useDownloadDir", true);
			ff.addArguments("--start-maximized");
			ff.setAcceptInsecureCerts(true);

			driver = runOn.equalsIgnoreCase("grid") ? new RemoteWebDriver(gridUrl, ff) : new FirefoxDriver(ff);
		}

		else if (browser.equalsIgnoreCase("edge")) {
			EdgeOptions edge = new EdgeOptions();
			HashMap<String, Object> edgePrefs = new HashMap<>();
			edgePrefs.put("profile.default_content_setting_values.notifications", 2);
			edge.setExperimentalOption("prefs", edgePrefs);
			edge.addArguments("--start-maximized");
			edge.setAcceptInsecureCerts(true);

			driver = runOn.equalsIgnoreCase("grid") ? new RemoteWebDriver(gridUrl, edge) : new EdgeDriver(edge);
		}
		System.out.println("Launching browser: " + browser);
		setDriver(driver);
//		wait.set(new WebDriverWait(driver, java.time.Duration.ofSeconds(10)));
		return driver;
	}

	public void quitDriver() {
		if (getDriver() != null) {
			getDriver().quit();
			driver.remove();
		}
	}
}
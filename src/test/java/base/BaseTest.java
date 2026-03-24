package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import io.github.bonigarcia.wdm.WebDriverManager;
import utils.ReportManager;
import utils.ScreenshotUtil;


public class BaseTest {
	public WebDriver driver;
    public WebDriverWait wait;

    public static ExtentReports extent;
    public static ExtentTest test;

    // Start Extent Report
    @BeforeSuite
    public void setupReport() {
        extent = ReportManager.getReport();
    }

    // Launch Browser
    @BeforeClass
    public void setup() {

        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--ignore-certificate-errors");
        options.addArguments("--allow-insecure-localhost");

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://demowebshop.tricentis.com/");
    }
    @BeforeMethod
    public void startTest(ITestResult result) {

        test = extent.createTest(result.getMethod().getMethodName());

    }

    // Capture result after every test
    @AfterMethod
    public void captureResult(ITestResult result) {

        try {

            if (result.getStatus() == ITestResult.FAILURE) {

                ScreenshotUtil.captureScreenshot(driver, result.getName());

                test.fail("Test Failed: " + result.getName());
            }

            else if (result.getStatus() == ITestResult.SUCCESS) {

                test.pass("Test Passed: " + result.getName());
            }

        } catch (Exception e) {

            System.out.println("Screenshot capture failed: " + e.getMessage());
        }
    }

    // Close browser after class
    @AfterClass
    public void closeBrowser() {

        if (driver != null) {
            driver.quit();
        }
    }

    // End Extent Report
    @AfterSuite
    public void tearDownReport() {

        extent.flush();
    }
}

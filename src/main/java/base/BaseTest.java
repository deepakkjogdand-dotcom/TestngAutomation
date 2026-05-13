package base;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import org.junit.*;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BaseTest {

    WebDriver driver;

    // Report Objects
    static ExtentReports extent;
    static ExtentSparkReporter spark;
    ExtentTest test;

    // Before Every Test
    @Before
    public void setup() {

        // Launch Browser
        driver = new ChromeDriver();

        driver.manage().window().maximize();
    }

    @BeforeClass
    public static void setupReport() {

        extent = new ExtentReports();

        spark = new ExtentSparkReporter("ExtentReport.html");

        extent.attachReporter(spark);
    }

    // Google Test
    @Test
    public void Google() {

        // Create Test in Report
        test = extent.createTest("Google Search Test");

        try {

            driver.get("https://www.google.com");

            driver.findElement(By.name("q"))
                    .sendKeys("Microsoft", Keys.ENTER);

            // Print Title
            System.out.println(driver.getTitle());

            // Pass Status
            test.pass("Google Search Test Passed");

        } catch (Exception e) {

            // Fail Status
            test.fail("Google Search Test Failed");

            // Print Error
            System.out.println(e.getMessage());
        }
    }

    // Instagram Login Test
    @Test
    public void Instagram() {

        test = extent.createTest("Instagram Login Test");

        try {

            //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));


            driver.get("https://www.instagram.com");

            // Username
            driver.findElement(By.xpath("//input[@name='q']")).sendKeys("jogdandd2000@gmail.com");

            // Password
            driver.findElement(By.xpath("//input[@name='pass']"))
                    .sendKeys("Pass@2000");

            // Login Button
            driver.findElement(By.xpath("//span[text()='Log in']")).click();

            // Print Title
            System.out.println(driver.getTitle());;

            test.pass("Instagram Login Test Passed");

        }
        catch (Exception e) {

            test.fail("Instagram Login Test Failed");

            try {

                String screenshotPath =
                        captureScreenshot("InstagramTest");

                test.addScreenCaptureFromPath(screenshotPath);

            } catch (IOException ioException) {

                ioException.printStackTrace();
            }

            System.out.println(e.getMessage());
        }
    }
    @AfterClass
    public static void closeReport() {

        extent.flush();
    }
    // After Every Test
    @After
    public void tearDown() {
   driver.quit();
        System.out.println("Extent Report Generated");
    }




    public String captureScreenshot(String testName) throws IOException {

        // Create screenshots folder
        new File("screenshots").mkdirs();

        // Take Screenshot
        TakesScreenshot ts = (TakesScreenshot) driver;

        File source = ts.getScreenshotAs(OutputType.FILE);

        // Screenshot path
        String path = "screenshots/" +
                testName + "_" +
                System.currentTimeMillis() +
                ".png";

        File destination = new File(path);

        // Copy screenshot
        FileUtils.copyFile(source, destination);

        return path;
    }
}
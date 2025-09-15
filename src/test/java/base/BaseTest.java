package base;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.RegistrationPage;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class BaseTest {
    protected WebDriver driver;


    public WebDriver intlizeDriver() throws IOException {
        Properties pro = new Properties();
        FileInputStream fs = new FileInputStream(
                System.getProperty("user.dir") + "/src/test/resources/globalData.properties"
        );

        pro.load(fs);
        String browser = System.getProperty("browser")==null ?pro.getProperty("browser"):System.getProperty("browser");
        System.out.println(browser);

        if (browser.contains("chrome")) {
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless");
            options.addArguments("--window-size=1920,1080");
            driver = new ChromeDriver(options);

        } else if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        } else if (browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        }
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        return driver;

    }

    public String getScreenshot(String testCaseName,WebDriver driver) throws IOException {

        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);

        // Save screenshot inside "reports" folder
        String destinationPath = System.getProperty("user.dir")
                + File.separator + "reports"
                + File.separator + testCaseName + ".png";
        File file = new File(destinationPath);

        FileUtils.copyFile(source, file);

        // Return relative path (so HTML can find it)
        return "." + File.separator + testCaseName + ".png";
    }

    @BeforeMethod
    public RegistrationPage setup() throws IOException {
        driver = intlizeDriver();
        RegistrationPage registrationPage = new RegistrationPage(driver);
        return registrationPage;
    }

    @AfterMethod
    public void teardown(){
        if (driver != null) {
            driver.quit();
        }
    }
}

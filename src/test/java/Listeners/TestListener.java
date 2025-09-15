package Listeners;

import base.BaseTest;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import java.io.IOException;

public class TestListener extends BaseTest implements ITestListener {

    ExtentReports extent =  ExtentReportNG.getReportObject();
    ThreadLocal<ExtentTest> threadLocal = new ThreadLocal();

    ExtentTest test;
    // Called when an individual test starts
    @Override
    public void onTestStart(ITestResult result) {

        test = extent.createTest(result.getMethod().getMethodName());
        threadLocal.set(test);
    }

    // Called when a test succeeds
    @Override
    public void onTestSuccess(ITestResult result) {
        threadLocal.get().log(Status.PASS,"Test passed");

    }

    // Called when a test fails
    @Override
    public void onTestFailure(ITestResult result) {
        threadLocal.get().fail(result.getThrowable());
        String filePath = null;
        try {
            driver = (WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (NoSuchFieldException e) {
            throw new RuntimeException(e);
        }
        try {
            filePath = getScreenshot(result.getMethod().getMethodName(),driver);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        threadLocal.get().addScreenCaptureFromPath(filePath,result.getMethod().getMethodName());
    }

    // Called when a test is skipped
    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("Test skipped: " + result.getName());
    }

    // Called when a test fails but is within success percentage
    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        System.out.println("Test failed but within success %: " + result.getName());
    }

    // Called each time a test fails but before retry (if retry analyzer is used)
    @Override
    public void onTestFailedWithTimeout(ITestResult result) {
        System.out.println("Test failed due to timeout: " + result.getName());
    }

    @Override
    public  void onFinish(ITestContext context){
        extent.flush();
    }
}

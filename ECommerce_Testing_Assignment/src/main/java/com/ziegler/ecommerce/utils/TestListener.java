package com.ziegler.ecommerce.utils;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.openqa.selenium.WebDriver;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        Object drv = result.getTestContext().getAttribute("driver");
        if (drv instanceof WebDriver) {
            String path = ScreenshotUtils.save((WebDriver) drv, result.getName());
            ReportManager.log("Failure screenshot: " + path);
        }
        ReportManager.log("Test FAILED: " + result.getName() + " - " + result.getThrowable());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ReportManager.log("Test PASSED: " + result.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        ReportManager.writeOut();
    }
}

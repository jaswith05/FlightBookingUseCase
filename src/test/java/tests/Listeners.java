package tests;

import org.testng.ITestListener;
import org.testng.ITestResult;
import base.BaseTest;
public class Listeners extends BaseTest implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        captureScreenshot(result.getName());
    }
}
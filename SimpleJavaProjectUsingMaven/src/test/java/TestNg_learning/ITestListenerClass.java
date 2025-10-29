package TestNg_learning;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.Test;
import org.testng.Assert;


public class ITestListenerClass implements ITestListener {
	
	@Override
    public void onTestStart(ITestResult result) {
        System.out.println("🚀 Test Started: " + result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("✅ Test Passed: " + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("❌ Test Failed: " + result.getName());
        // Here you can add code to take a screenshot
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("⚠️ Test Skipped: " + result.getName());
    }

}

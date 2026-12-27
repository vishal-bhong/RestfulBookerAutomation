package listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;

// TestNG calls these methods automatically during test execution.
public class TestExecutionListener implements ITestListener {

    private String name(ITestResult result) {
        return result.getTestClass().getRealClass().getSimpleName()
                + "." + result.getMethod().getMethodName();
    }

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("[START] " + name(result));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("[PASS] " + name(result) + duration(result));
    }

    @Override
    public void onTestFailure(ITestResult result) {
        Throwable error = result.getThrowable();

        // Print the exception type without exposing sensitive data.
        System.out.println("[FAIL] " + name(result) + duration(result)
                + (error == null ? "" : " | "
                + error.getClass().getSimpleName()));
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("[SKIP] " + name(result));
    }

    private String duration(ITestResult result) {
        return " | " + (result.getEndMillis() - result.getStartMillis())
                + " ms";
    }
}
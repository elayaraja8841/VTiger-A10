package genericUtility;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ListenersImplementation implements ITestListener {
	JavaUtility jUtil= new JavaUtility();
	String dateTimeStamp = jUtil.getCalendarDetails("DD-MM-YYYY hh-mm-ss");
	ExtentReports reports;
	ExtentTest test;

	@Override
	public void onTestStart(ITestResult result) {
		String methodName=result.getMethod().getMethodName();
		System.out.println(methodName +"   Test method Started");
		
		Reporter.log(methodName+"  Test method Started");
		//Logging every test methods in the extent reports
		test =reports.createTest(methodName);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String methodName=result.getMethod().getMethodName();
		System.out.println(methodName +"Test method Successfully Executed");
		Reporter.log(methodName+"Test method Successfully Executed");
		
		//Logging the status as PASS for test method passed
		test.log(Status.PASS,methodName+"Test Method successfully executed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String methodName=result.getMethod().getMethodName();
		System.out.println(methodName +"Test method failed");
		Reporter.log(methodName+"Test method failed");
		
		//Logging the status as FAIL for test method failed
		test.log(Status.FAIL, methodName+"Test Method failed");
		
		//Logging the INFO  for test method failed about its Throwable message
		test.log(Status.INFO,result.getThrowable());
		
		//taking webpage Screenshot
		String screenshotName=methodName+"-"+dateTimeStamp;
		SeleniumUtility sUtil =new SeleniumUtility();
		try {
			String path = sUtil.getWebpageScreenshot(BaseClass.sDriver, screenshotName);
			//Attaching screenshot to the report for the failed test method
			test.addScreenCaptureFromPath(path);
		}
		catch(IOException e) {
			e.printStackTrace();
		}
		
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String methodName=result.getMethod().getMethodName();
		System.out.println(methodName +"Test method skipped");
		
		Reporter.log(methodName+"Test method skipped");
		
		//Logging the Status as SKIP for test mathod skipped
		test.log(Status.SKIP, methodName+"Test Method skipped");
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {

	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		

	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("Suite execution started");
		
		//Configuration of Extent reports
		ExtentSparkReporter reporter = new ExtentSparkReporter(".\\Extent Reports\\report-"+dateTimeStamp+".html");
		reporter.config().setDocumentTitle("QA Report");
		reporter.config().setReportName("VTiger Report");
		reporter.config().setTheme(Theme.STANDARD);
		
		//Generate an empty report and add system info
		reports =new ExtentReports();
		reports.attachReporter(reporter);
		reports.setSystemInfo("Base Url", "http://localhost:8888");
		reports.setSystemInfo("base OS", "Windows");
		
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("Suite execution finished");
		//Flushing the generated report
		reports.flush();

	}
	
}

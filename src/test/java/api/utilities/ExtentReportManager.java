package api.utilities;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager implements ITestListener {
    public ExtentSparkReporter sparkReporter;
    public ExtentReports extent;
    public ExtentTest test;

    String repName;

    public void onStart(ITestContext testContext) {
        String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date()); // timestamp
        repName = "Test-Report-" + timeStamp + ".html";
        sparkReporter = new ExtentSparkReporter(".\\reports\\" + repName); // specify location of the report

        sparkReporter.config().setDocumentTitle("RestAssuredAutomationProject");
        sparkReporter.config().setReportName("Pet Store Users API");
        sparkReporter.config().setTheme(Theme.DARK);

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);
        extent.setSystemInfo("Application", "Test Automation");
        extent.setSystemInfo("User Name", System.getProperty("user.name"));
        extent.setSystemInfo("Environment", "QA");

        String os = testContext.getCurrentXmlTest().getParameter("os");
        extent.setSystemInfo("Operating System", os);

        String browser = testContext.getCurrentXmlTest().getParameter("browser");
        extent.setSystemInfo("Browser", browser);
    }

        public void onTestSuccess(ITestResult result)
        {
        	test=extent.createTest(result.getName());
        	test.assignCategory(result.getMethod().getGroups());
        	test.log(Status.PASS, "Test Passed");        	
        }
        public void onTestFailure(ITestResult result)
        {
        	test=extent.createTest(result.getName());
        	test.assignCategory(result.getMethod().getGroups());
        	test.log(Status.FAIL, "Test Failed");
        	test.log(Status.FAIL, result.getThrowable().getMessage());
        }
        public void onTestSkipped(ITestResult result) {
        	test=extent.createTest(result.getName());
        	test.assignCategory(result.getMethod().getGroups());
        	test.log(Status.SKIP, "Test Failed");
        	test.log(Status.SKIP, result.getThrowable().getMessage());
        }
    public void onFinish(ITestContext testContext)
    {
    	extent.flush();
    }
    }



package Utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager  {

    public static ExtentReports extent;

    public static ExtentReports getReport() {

        ExtentSparkReporter reporter =
        new ExtentSparkReporter("./Reports/ExtentReport.html");

        reporter.config().setReportName("Automation Report");

        extent = new ExtentReports();

        extent.attachReporter(reporter);

        return extent;
    }
}
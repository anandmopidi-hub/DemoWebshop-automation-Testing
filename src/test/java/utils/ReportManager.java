package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ReportManager {
	private static ExtentReports extent;

    public static ExtentReports getReport() {

        if (extent == null) {

            // Report file location
            ExtentSparkReporter spark =
                    new ExtentSparkReporter("reports/ExtentReport.html");

            // Report Title (browser tab title)
            spark.config().setDocumentTitle("Automation Test Report");

            // Report Name (main heading)
            spark.config().setReportName("Demo Site Reports Framwork");

            // Create ExtentReports object
            extent = new ExtentReports();

            // Attach reporter
            extent.attachReporter(spark);

            // System information in report
            extent.setSystemInfo("Tester", "Mopidi Anand");
            extent.setSystemInfo("Environment", "QA");
            extent.setSystemInfo("Browser", "Chrome");
            extent.setSystemInfo("OS", "Windows 11");
        }

        return extent;
    }
}
	



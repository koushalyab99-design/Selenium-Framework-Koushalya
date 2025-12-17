package resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportNG {


	public static ExtentReports extentReportConfig()
	{
		String  Path=System.getProperty("user.dir")+ "\\reports\\Extentreport.html";
		ExtentSparkReporter reporter = new ExtentSparkReporter(Path);
		reporter.config().setReportName("Automatio - Results");
		reporter.config().setDocumentTitle("Test Results");

	    ExtentReports extentReport = new ExtentReports();
		extentReport.attachReporter(reporter);
		extentReport.setSystemInfo("Tester", "Koushalya");
		return extentReport;

	}
}

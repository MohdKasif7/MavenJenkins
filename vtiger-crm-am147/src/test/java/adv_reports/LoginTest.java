package adv_reports;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class LoginTest {
	
	@Test
	public void LoginTest() {
		
		ExtentSparkReporter spark = new ExtentSparkReporter("./Advance_Reports/Report.html");
		
		spark.config().setDocumentTitle("FbLoginReport");
		
		spark.config().setTheme(Theme.STANDARD);
		
		ExtentReports report = new  ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("key1" , "Value1");
		report.setSystemInfo("Key2", "Value2");
		report.setSystemInfo("Key3", "Value3");
		
		
		ExtentTest test = report.createTest("FbLoginTest");
		test.log(Status.INFO, "This is info.....!");
		test.log(Status.FAIL, "This is Failed....!");
		test.log(Status.PASS, "This is Pased.....!");
		test.log(Status.SKIP, "This is Skip......!");
		test.log(Status.WARNING, "This is Warning....!");
		
		

	}

	@Test
	public void InstaLoginTest() {
		
		ExtentSparkReporter spark = new ExtentSparkReporter("./Advance_Reports/Report1.html");
		
		spark.config().setDocumentTitle("InstaLoginReport");
		
		spark.config().setTheme(Theme.STANDARD);
		
		ExtentReports report = new  ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("key1" , "Value1");
		report.setSystemInfo("Key2", "Value2");
		report.setSystemInfo("Key3", "Value3");
		
		
		ExtentTest test = report.createTest("InstaLoginTest");
		test.log(Status.INFO, "This is info.....!");
		test.log(Status.FAIL, "This is Failed....!");
		test.log(Status.PASS, "This is Pased.....!");
		test.log(Status.SKIP, "This is Skip......!");
		test.log(Status.WARNING, "This is Warning....!");
		
		
//		Compulsory
		report.flush();
		
		
	
		
	}

	
}

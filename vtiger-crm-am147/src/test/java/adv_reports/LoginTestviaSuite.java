package adv_reports;

import java.security.PublicKey;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class LoginTestviaSuite {
	
	ExtentReports report;


	    @BeforeSuite
	    public void repConfig() {
		ExtentSparkReporter spark = new ExtentSparkReporter("./Advance_Reports/ReportSuite.html");
		
		spark.config().setDocumentTitle("FbLoginReport");
		
		spark.config().setTheme(Theme.STANDARD);
		
	    report = new  ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("key1" , "Value1");
		report.setSystemInfo("Key2", "Value2");
		report.setSystemInfo("Key3", "Value3");
		
	    }
	    
	    
	    
	    @Test
		public void fbLoginTest() {
		ExtentTest test = report.createTest("FbLoginTest");
		test.log(Status.INFO, "This is info.....!");
		test.log(Status.FAIL, "This is Failed....!");
		test.log(Status.PASS, "This is Pased.....!");
		test.log(Status.SKIP, "This is Skip......!");
		test.log(Status.WARNING, "This is Warning....!");
		}
	    

	    
	

	@Test
	public void InstaLoginTest() {

		ExtentTest test = report.createTest("InstaLoginTest");
		test.log(Status.INFO, "This is info.....!");
		test.log(Status.FAIL, "This is Failed....!");
		test.log(Status.PASS, "This is Pased.....!");
		test.log(Status.SKIP, "This is Skip......!");
		test.log(Status.WARNING, "This is Warning....!");
		
	}
     
	
		@AfterSuite
		public void reBackup() {
			report.flush();
		}
	
		
	}

	





package crm.leads;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class CreateLeadsTest {
		public static void main(String[] args) throws InterruptedException {
//			browser opening
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

//			login
			driver.get("http://localhost:8888/");

//			enter username and password 
			WebElement username = driver.findElement(By.name("user_name"));
			username.sendKeys("admin");
			WebElement password = driver.findElement(By.name("user_password"));
			password.sendKeys("manager");

//			click on login button
			driver.findElement(By.id("submitButton")).click();

//			create one contact
//			click on contacts link
			driver.findElement(By.linkText("Leads")).click();

//			click on plus icon
			driver.findElement(By.cssSelector("img[title='Create Lead...']")).click();

//			fill the form
			String orgName = "Sharma";
			WebElement orgField = driver.findElement(By.name("lastname"));
			orgField.sendKeys(orgName);
			
			String CompanyName = "Test Yantra";
			WebElement ComName = driver.findElement(By.name("company"));
			ComName.sendKeys(CompanyName);
			
			WebElement source = driver.findElement(By.name("leadsource"));
            Select selc = new Select(source);
            selc.selectByVisibleText("Conference");
            
            WebElement industry = driver.findElement(By.name("industry"));
            Select selc1 = new Select(industry);
            selc1.selectByVisibleText("Consulting");
            
           String MobNum = "7524893143";
            WebElement num = driver.findElement(By.id("mobile")); 
            num.sendKeys(MobNum);
            
           
			
			
//			save 
			driver.findElement(By.cssSelector("input[title='Save [Alt+S]']")).click();

//			verification
			String LastName = driver.findElement(By.id("dtlview_Last Name")).getText();
			String Company = driver.findElement(By.id("dtlview_Company")).getText();

			
			
			boolean status = LastName.equals(orgName) &&  Company.equals(CompanyName);
			if (status) {
				System.out.println("Leads created successfully!!!");
			} else {
				System.out.println("Failed.....");
			}

//			logout
			WebElement profile = driver.findElement(By.cssSelector("img[src='themes/softed/images/user.PNG']"));
			profile.click();
			driver.findElement(By.linkText("Sign Out")).click();

//			browser closing
			Thread.sleep(3000);
			driver.quit();
		}
	}



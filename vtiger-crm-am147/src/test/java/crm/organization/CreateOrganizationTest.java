package crm.organization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class CreateOrganizationTest {


		public  static void main(String[] args) throws InterruptedException {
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
//			click on Organization link
			driver.findElement(By.linkText("Organizations")).click();

//			click on plus icon
			driver.findElement(By.cssSelector("img[title='Create Organization...']")).click();

//			fill the form
			String orgName = "IQOR";
			WebElement orgField = driver.findElement(By.name("accountname"));
			orgField.sendKeys(orgName);
			
			
			WebElement industry = driver.findElement(By.name("industry"));
			Select selc = new Select(industry);
			selc.selectByValue("Finance");
			
			WebElement type = driver.findElement(By.name("accounttype"));
			Select selc1 = new Select(type);
			selc1.selectByIndex(2);
			
			WebElement Assign = driver.findElement(By.xpath("//input[@name='assigntype' and @value='T']"));
			Assign.click();
			
			String Emailid = "Kasif.itpro@gmail.com";
			WebElement Email = driver.findElement(By.id("email1"));
			Email.sendKeys(Emailid);
			Thread.sleep(2000);
					

//			save 
			driver.findElement(By.cssSelector("input[title='Save [Alt+S]']")).click();

//			verification
			String actOrgName = driver.findElement(By.id(" dtlview_Organization Name")).getText();
			String EmailVerify = driver.findElement(By.linkText("kasif.itpro@gmail.com")).getText();

			
			
			boolean status = actOrgName.equals(orgName) && EmailVerify.equals(Emailid) ;
			if (status) {
				System.out.println("Organizations created successfully!!!");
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

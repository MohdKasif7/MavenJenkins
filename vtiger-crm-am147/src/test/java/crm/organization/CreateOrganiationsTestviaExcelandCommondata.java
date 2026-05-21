package crm.organization;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CreateOrganiationsTestviaExcelandCommondata {
	
	public static void main(String[] args) throws IOException, InterruptedException {
		
		FileInputStream fis = new FileInputStream("./src/test/resources/CommonData1.properties");
		
		Properties pObj = new Properties();
		pObj.load(fis);
		
		String BROWSER = pObj.getProperty("bro");
		String USERNAME = pObj.getProperty("un");
		String PASSWORD = pObj.getProperty("pwd");
		String URL = pObj.getProperty("url");
		
		
		int ranNum = (int) (Math.random()*1000);
		
		FileInputStream fis1 = new FileInputStream("./src/test/resources/testScriptData.xlsx");
		
		Workbook wb = WorkbookFactory.create(fis1);
		Cell cell =  wb.getSheet("Details").getRow(6).getCell(0);
		
		String value = cell.getStringCellValue() + ranNum;
		
		WebDriver driver = null ;
		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
			
		}else if (BROWSER.equals("edge")) {
			driver = new ChromeDriver();
			
		}else if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
			
		}else {
			driver = new ChromeDriver();
		}
		
		
		
//		WebDriver driver1 =  new ChromeDriver();
//		driver1.manage().window().maximize();
//		driver1.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//		
		
//		driver.get("http://localhost:8888/");
		driver.get(URL);
		
		WebElement un = driver.findElement(By.name("user_name"));
		un.sendKeys(USERNAME);
		
		WebElement pwd = driver.findElement(By.name("user_password"));
		pwd.sendKeys(PASSWORD);
		
		
		WebElement loginbtn = driver.findElement(By.id("submitButton"));
		loginbtn.click();
		
		driver.findElement(By.linkText("Organizations")).click();
		
		driver.findElement(By.cssSelector("img[src='themes/softed/images/btnL3Add.gif']")).click();
		Thread.sleep(2000);
		
		String RanOrgName = value ;
		WebElement orgname = driver.findElement(By.name("accountname"));
		orgname.sendKeys(RanOrgName);
		
		WebElement phone = driver.findElement(By.id("phone"));
		phone.sendKeys("7524893144");
		
		WebElement email = driver.findElement(By.id("email1"));
	    email.sendKeys("Kasif.itpro@gmail.com");
		
	   driver.findElement(By.cssSelector("input[value='Save']")).click();
	   
//		verification
		String actOrgName = driver.findElement(By.id(" dtlview_Organization Name")).getText();
		String EmailVerify = driver.findElement(By.linkText("kasif.itpro@gmail.com")).getText();

		
		
		boolean status = actOrgName.equals(RanOrgName); //&& EmailVerify.equals(Emailid) ;
		if (status) {
			System.out.println("Organizations created successfully!!!");
		} else {
			System.out.println("Failed.....");
		}

//		logout
		WebElement profile = driver.findElement(By.cssSelector("img[src='themes/softed/images/user.PNG']"));
		profile.click();
		driver.findElement(By.linkText("Sign Out")).click();

//		browser closing
		Thread.sleep(3000);
		driver.quit();
	   
	   
	   
	   
	   
	   
	   
	   
		
		
	}

}

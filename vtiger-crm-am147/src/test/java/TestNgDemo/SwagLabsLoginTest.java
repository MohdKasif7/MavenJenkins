package TestNgDemo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class SwagLabsLoginTest {
	
	@Test(dataProvider = "getData")
	
	public void login(String username , String password) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://www.saucedemo.com/");
		
		driver.findElement(By.id("user-name")).sendKeys("username");
		new Actions(driver).pause(Duration.ofSeconds(1)).sendKeys(Keys.TAB+username  + Keys.TAB + password + Keys.ENTER).build().perform();
		
		Thread.sleep(1000);
		driver.quit();

	}
	

	@DataProvider
	public  String [][] getData(){
		
		String cred[][] = new String[2][2];
		
		cred[0][0]="standard_user";
		cred[0][1]="secret_sauce";
		cred[1][0]="locked_out_user";
		cred[1][1]="secret_sauce";
		
		return cred;
		    
	}
	
	
}

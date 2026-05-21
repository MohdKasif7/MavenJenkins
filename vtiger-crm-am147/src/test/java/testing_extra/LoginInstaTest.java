package testing_extra;

import java.time.Duration;
import java.util.concurrent.ConcurrentHashMap.KeySetView;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginInstaTest {
	
	@Test(dataProvider = "getData")
	public static void main(String username , String password) throws InterruptedException {
		 WebDriver driver = new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		 
		 driver.get("https://www.instagram.com/");
		 
//		 String username = "__Kashif_7";
//		 String password = "Sabbagh@123";
//		 
		 new Actions(driver)
		 .pause(Duration.ofSeconds(1))
		 .sendKeys(username + Keys.TAB + password + Keys.ENTER)
		 .build() .perform();
		 
		 Thread.sleep(2000);
		 driver.quit();
		
	}
	
	@DataProvider
	public String [][]  getData(){
		String [][] cred = new String[5][2];
		
		cred[0][0] = "Kashif";
		cred[0][1] = "Rana@123";
		
		cred[1][0] = "Sumit";
		cred[1][1] = "Sumit@123";
		
		cred[2][0] = "Avinash";
		cred[2][1] = "Avinash@123";
		
		cred[3][0] = "Parvesh";
		cred[3][1] = "Parvesh@123";
		
		cred[4][0] = "Hemant";
		cred[4][1] = "Hemant@123";
		
		
		
		
		return cred;
	}
		
		
	}



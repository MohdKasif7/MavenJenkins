package pom_extra;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

class FacebookLoginPage{
	
	// initialization
	public FacebookLoginPage(WebDriver driver) {
		PageFactory.initElements( driver, this);	
	}
	
	
  // declaration
	@FindBy(name="email")
	private WebElement un ;
	
	public WebElement getun() {
		return un;
	} 
	
	
	
	@FindBy(name="pass")
	private WebElement pwd;
	
	public WebElement getpwd() {
		return pwd;
	}
	
	
	@FindBy(xpath = "//span[text()='Log in']")
	private WebElement loginbtn;
	
	public WebElement getloginbtn() {
		return loginbtn ;
	}
	
}	
	
	
	class FacebookCNAPage{
		
	}
	
	class FBHomePage{
		
	}
	
	

public class FacebookTest {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
		
//		Utilization
		FacebookLoginPage lp = new FacebookLoginPage(driver);
		WebElement un = lp.getun();
		WebElement pwd = lp.getpwd();
		WebElement loginbtn = lp.getloginbtn();
		
		
		driver.navigate().refresh();
		Thread.sleep(2000);
		
		un.sendKeys("admin");
		pwd.sendKeys("manager");
		loginbtn.click();
		
		
		Thread.sleep(2000);
		
		
		
	}
	
	

}

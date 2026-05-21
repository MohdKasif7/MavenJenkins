package pom_extra;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;


class InstagramLoginPage{
	public InstagramLoginPage(WebDriver driver) {
		
	}
	
	@FindBy(name="email")
	private WebElement un;
	
	public WebElement getun() {
		return un;
	}
	
	
	
	
//	@FindAll ---- OR Operator
	@FindAll({
		
		@FindBy(name = "email"),
		@FindBy(name = "username")
		
	})
	private WebElement un1;
	
	public WebElement getun1() {
		return un1;
	}
	
	
	
//    @FindAll ----- AND Operator
//	@FindAll ({
//		
//		@FindBy(name = "email"),
//		@FindBy(name = "username")
//		
//	})
//	private WebElement un2;
//	
//	public WebElement getun2() {
//		return un2;
//	}
	
	
	
	
	
	
	
	
	
	@FindBy(name="pass")
	private WebElement pwd;
	
	public WebElement getpwd() {
		return pwd;
	}
	
	
	@FindBy(xpath = "//span[text() ='Log in']")
	private WebElement loginbtn;
	
	public WebElement getloginbtn() {
		return loginbtn;
	}
	
}




public class InstagramTest {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.instagram.com/");
		Thread.sleep(2000);
		
	   InstagramLoginPage  lp = new InstagramLoginPage(driver);
	   WebElement un = lp.getun1();
	   WebElement pwd = lp.getpwd();
	   WebElement loginbtn = lp.getloginbtn();
	   
	   driver.navigate().refresh();
	   Thread.sleep(2000);
	   
	   un.sendKeys("admin");
	   pwd.sendKeys("manager");
	   loginbtn.click();
	   
	   Thread.sleep(2000);
	   driver.navigate().refresh();
	   
	   
	   un.sendKeys("123Admin");
	   pwd.sendKeys("Manager@123");
	   loginbtn.click();
	   
	   Thread.sleep(2000);
	   driver.quit();
		
	}

}

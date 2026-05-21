package testing_extra;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class HelperAttribute2Test {
	
	private static final boolean True = false;

	@Test(invocationCount = 7 ,threadPoolSize = 7)
	public void Case1() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		Thread.sleep(500);
		driver.quit();
		
	}
	
	@Test(enabled = false)
	public void Case2() throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		Thread.sleep(500);
		driver.quit();
		
	}
	
	@Test(enabled = false)
	public void Case3() throws InterruptedException {
		WebDriver driver = new FirefoxDriver();
		Thread.sleep(500);
		driver.quit();
		
	}
	 
	@Test
	public void Case4() throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		Thread.sleep(500);
		driver.quit();
		
	}
	
	@Test
	public void Case5() throws InterruptedException {
		WebDriver driver = new FirefoxDriver();
		Thread.sleep(500);
		driver.quit();
		
	}
	

}

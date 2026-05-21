package types_of_execution;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Demo2Test {
	
	@Test
	public void Case2() {
		System.out.println("This is Case 2");
		WebDriver driver = new ChromeDriver();
		driver.quit();
	}
	
	@Test
	public void Case22() {
		System.out.println("This is Case22");
		WebDriver driver = new ChromeDriver();
		driver.quit();
	}
	
	@Test
	public void Case222() {
		System.out.println("This is Case 222");
		WebDriver driver = new ChromeDriver();
		driver.quit();
	}

}

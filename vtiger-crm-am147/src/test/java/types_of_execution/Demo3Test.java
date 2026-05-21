package types_of_execution;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Demo3Test {
	
	@Test
	public void Case3() {
		System.out.println("This is Case 3");
		WebDriver driver = new ChromeDriver();
		driver.quit();
	}
	
	@Test
	public void Case33() {
		System.out.println("This is Case33");
		WebDriver driver = new ChromeDriver();
		driver.quit();
	}
	
	@Test
	public void Case333() {
		System.out.println("This is Case 333");
		WebDriver driver = new ChromeDriver();
		driver.quit();
	}

}

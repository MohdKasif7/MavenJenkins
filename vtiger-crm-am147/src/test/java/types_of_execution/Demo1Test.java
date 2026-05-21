package types_of_execution;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Demo1Test {
	
	@Test
	public void Case1() {
		System.out.println("This is Case 1");
		WebDriver driver = new ChromeDriver();
		driver.quit();
	}
	
	@Test
	public void Case11() {
		System.out.println("This is Case 11");
		WebDriver driver = new ChromeDriver();
		driver.quit();
		
	}
	
	@Test
	public void Case111() {
		System.out.println("This is Case 111");
		WebDriver driver = new ChromeDriver();
		driver.quit();
		
	}
}

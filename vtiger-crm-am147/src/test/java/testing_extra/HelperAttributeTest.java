package testing_extra;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HelperAttributeTest {
	
//	Why we go for priority?
// -- to change the order of execution 
	
  
//	@Test(priority = -1)
//	public void CreateCity() {
//		System.out.println("Create Okhla");
//		Assert.assertTrue(false); // when you itself try to failed the condition then use
//		Assert.assertTrue(true);
		
//	}
//	
//	@Test(priority = 0)
//	public void ModifyCity() {
//		System.out.println("Modify to Noida");
//		
//	}
//	
//	@Test(priority = 1)
//	public void DeleteCity() {
//		System.out.println("Noida Delete");
//		
//	}
	
	@Test
	public void CreateCity() {
		System.out.println("Create Okhla");
		Assert.assertTrue(false);
		
	}
	
	@Test
	public void ModifyCity() {
		System.out.println("Create Okhla");
		System.out.println("Modify to Noida");
		
	}
	
	
	@Test
   public void DeleteCity() {
		System.out.println("Create Noida");
		System.out.println("Noida Delete");
	
   }
	
}
	
	
	
	




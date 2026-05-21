package testing_extra;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Demo1Test {

	@Test
	public void Case1() {
		Reporter.log("Hey", true);
	}
	
	@Test
	public void Case2() {
		Reporter.log("Hello",true);
		
	}
}

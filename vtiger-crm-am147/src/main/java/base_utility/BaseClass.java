package base_utility;

import org.testng.annotations.BeforeClass;

import generic_utility.FileUtility;

public class BaseClass {

	@BeforeClass
	public void openBrowser() {
		FileUtility fUtil = new fUtil.getDataFromPropertiesFile("bro");
		
		
	}

	
	
}

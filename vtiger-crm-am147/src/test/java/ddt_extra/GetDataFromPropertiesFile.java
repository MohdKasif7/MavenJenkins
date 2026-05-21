 package ddt_extra;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class GetDataFromPropertiesFile {
	public static void main(String[] args) throws IOException {

//		step 1 - get the java representation of Object File 
		FileInputStream fis = new FileInputStream("./src/test/resources/CommonData1.properties");
	
		
//	  step 2 - load all the keys by using load() of the properties class
		Properties pObj = new Properties();
		pObj.load(fis);
		

//      step 3 - get the values by giving the keys, in the getProperty(Key)
		String Browser = pObj.getProperty("bro");
		String URL = pObj.getProperty("url");
		String Username = pObj.getProperty("un");
		String Password = pObj.getProperty("pwd");
		
		System.out.println("Browser");
		System.out.println("URL");
		System.out.println("Username");
		System.out.println("Password");
		
	}

}
 
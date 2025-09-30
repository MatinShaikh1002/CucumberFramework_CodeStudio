package Utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

public class ReadConfig {
	
	public Properties prop;
	public FileInputStream file;
	
	// constructor
	
	public ReadConfig() {
		
		
		prop=new Properties();
		try {
			
			file=new FileInputStream("config.properties");
			prop.load(file);
			
		} catch (Exception e) {
		
			
			e.printStackTrace();
		}
		
		
	}
	
	public String getBrowser() {
		
		// Read the browser value from config.proprties file
		String browserValue=prop.getProperty("browser");
		if(browserValue!=null) {
			
			return browserValue;
		}else {
			
			throw new RuntimeException ("Browser value is notg present in properties file");
		}
	}

}

package utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyFileUtility {
	
	public String getDataFromPropertyFile(String key) throws IOException{
		 
		FileInputStream fis = new FileInputStream("C:\\\\Users\\\\Roshan\\\\Desktop\\\\sausedemo.properties");
		Properties prop = new Properties();
		prop.load(fis);
		String value = prop.getProperty(key);
		return value;
		
	}

}

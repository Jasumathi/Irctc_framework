package generic_utilities;

import java.io.FileInputStream;
import java.util.Properties;

public class property_utility {

	public String readfromproperty(String key) throws Throwable{
		FileInputStream fis = new FileInputStream("./src/test/resources/irctc_comm_data.properties");
		Properties p = new Properties();
		p.load(fis);
		String value = p.getProperty(key);
		return value;


	}

}

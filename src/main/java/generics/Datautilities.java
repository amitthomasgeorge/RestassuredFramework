package generics;

import java.io.*;
import java.util.Properties;
public class Datautilities {

	public String readData(String key) throws Exception{
		Properties property=new Properties();
		property.load(new FileInputStream(Autoconstant.propertyfile));
		return property.getProperty(key);
	}
}

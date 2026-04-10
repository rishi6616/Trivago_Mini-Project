package utilities;

import java.io.FileInputStream;
import java.util.Arrays;
import java.util.Properties;

public class ConfigReader{
	private Properties pros=new Properties();
	
	public ConfigReader() throws Exception {
		FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"/src/test/resources/trivago_config.properties");
		pros.load(fis);
	}
	
	public String getCity() {
		return pros.getProperty("City");
	}
	
	public int getAdultsCount() {
		return Integer.parseInt(pros.getProperty("Adult_count"));
	}
	
	public int getRoomCount() {
		return Integer.parseInt(pros.getProperty("Rooms_count"));
	}

	public String getUrl() {
		return pros.getProperty("url");
	}}
	

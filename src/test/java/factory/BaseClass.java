package factory;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class BaseClass {
	
	private static WebDriver driver;
	private static Properties p;
	
	
	public static WebDriver initi_driver() throws IOException {
		
		String br =getProperties().getProperty("browser").toLowerCase();
		
		//String br = p.getProperty("browser").toLowerCase();
		switch(br) {
		case "chrome" : driver = new ChromeDriver(); break;
		case "edge" : driver = new EdgeDriver(); break;
		default : System.out.println("Invalid browser");
		}
		//driver = new ChromeDriver();
		driver.manage().window().maximize();
		return driver;
	}

	public static WebDriver getDriver() {
		return driver;
	}
	
	public static void quitDriver() {
		driver.quit();
	}
	
	public static Properties getProperties() throws IOException {
		 p = new Properties();
		FileReader file = new FileReader(System.getProperty("user.dir")+ "\\src\\test\\resources\\config.properties");
		p.load(file);
		return p;
	}
}

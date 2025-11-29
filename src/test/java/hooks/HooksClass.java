package hooks;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import factory.BaseClass;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class HooksClass {
	
	Properties p;
	WebDriver driver;
	
	@Before
	public void setup() throws IOException {
		/*
		driver = new ChromeDriver();
		driver.get("https://tutorialsninja.com/demo/");
	    driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		*/
		driver = BaseClass.initi_driver();
		p = BaseClass.getProperties();
		driver.get(p.getProperty("appUrl"));
		
		// BaseClass.getDriver().get("https://tutorialsninja.com/demo/");

	}
	
	@After
	public void tearDown() {
		BaseClass.quitDriver();
	}
	
	@AfterStep
	public void getScreenshot(Scenario scenario) {
		if(scenario.isFailed()) {
			TakesScreenshot ts = (TakesScreenshot) driver;
			byte[] screen = ts.getScreenshotAs(OutputType.BYTES);
			scenario.attach(screen, "image/png", scenario.getName());
		}
		
	}

}

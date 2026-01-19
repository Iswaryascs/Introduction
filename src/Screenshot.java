import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.apache.commons.io.FileUtils;

public class Screenshot {

	public static void main(String[] args) throws IOException {
		/*
		 * WebDriver driver = new EdgeDriver(); driver.manage().window().maximize();
		 * driver.manage().deleteAllCookies();
		 * 
		 * driver.get("http://google.com"); 
		 * //take Screenshot 
		 * File src =((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		 * FileUtils.copyFile(src,new
		 * File("C:\\Users\\i.chandra.sekar\\Documents//screenshot.png"));
		 * 
		 */
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("http://google.com");
		
		File src= ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src, new File("C:\\Users\\i.chandra.sekar\\Documents//screenshot1.png"));
		
	}

}

import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.edge.EdgeDriver;

public class MultipleWindow {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		//Switching window
		driver.switchTo().newWindow(WindowType.WINDOW);
		//Tab
		//driver.switchTo().newWindow(WindowType.TAB);
		
		Set<String> handles =driver.getWindowHandles();
		Iterator<String> it = handles.iterator();
		String parentWindow = it.next();
		String childWindow = it.next();
		
		driver.switchTo().window(childWindow);
		driver.get("https://courses.rahulshettyacademy.com/courses");
		
		String name = driver.findElement(By.cssSelector("[title='All-Access Membership']")).getText();
		//To Explicitly get first course everytime
		//driver.findElements(By.cssSelector("a[href*='https://rahulshettyacademy.com']")).get(1).getText();
		
		driver.switchTo().window(parentWindow);
		WebElement title = driver.findElement(By.cssSelector("[name='name']"));
		title.sendKeys(name);
		
		//Partila screenshot
		File file = title.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(file, new File("logo.jpg"));
		
		//Get Width and Height
		
		System.out.println(title.getRect().getDimension().getHeight());
		System.out.println(title.getRect().getDimension().getWidth());
		
		
		

	}

}

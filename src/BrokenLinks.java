import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class BrokenLinks {

	public static void main(String[] args) throws  IOException, URISyntaxException {
		
		WebDriver driver = new EdgeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		//String url= driver.findElement(By.cssSelector("a[href*='brokenlink']")).getDomProperty("href");
		
		//HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection(); -- Deprecated
		List<WebElement> links = driver.findElements(By.cssSelector("li[class*='gf-li'] a"));
		
		//SoftAssert
		SoftAssert a = new SoftAssert();
				
		for(WebElement link : links)//enhanced for loop
		{
			String url = link.getDomAttribute("href");
			try {
			URI uri = new URI(url);	                
			HttpURLConnection conn = (HttpURLConnection) uri.toURL().openConnection();
			conn.setRequestMethod("HEAD");
			conn.connect();
			int resCode = conn.getResponseCode();
			System.out.println(resCode);
			a.assertTrue(resCode<400, "The link with text "+link.getText()+" is broken with code "+resCode);
			
		 } catch (Exception e) 
			{
              System.out.println("Exception for URL: " + url);
			}
			
		}
		a.assertAll();// to catch and report all failures
		
		

	}

}

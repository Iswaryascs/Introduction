import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;

public class Calendar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String year = "2027";
		 String month = "7";
		String date = "7";
		String[] exepectedList = {month,date,year};
		
		WebDriver driver = new EdgeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");;
		
		driver.findElement(By.className("react-date-picker__inputGroup")).click();
		driver.findElement(By.cssSelector(".react-calendar__navigation__label")).click();
		driver.findElement(By.cssSelector(".react-calendar__navigation__label")).click();
		driver.findElement(By.xpath("//button[text()='"+year+"']")).click();
		driver.findElements(By.xpath("//button/abbr")).get(Integer.parseInt(month)-1 ).click();//converting string into Int
		//driver.findElements(By.xpath("//button/abbr")).get(month-1 ).click();
		driver.findElement(By.xpath("//abbr[text()='"+date+"']")).click();
		
		//Assertion
		
		List<WebElement> actualList= driver.findElements(By.cssSelector(".react-date-picker__inputGroup__input"));
		for(int i=0; i<actualList.size(); i++)
		{
			System.out.println(actualList.get(i).getDomAttribute("value"));
			Assert.assertEquals(actualList.get(i).getDomAttribute("value"), exepectedList[i]);
		}
		
		
		
		
		
		

	}

}

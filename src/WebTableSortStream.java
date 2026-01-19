import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;

public class WebTableSortStream {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new EdgeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		
		//Click on column
		driver.findElement(By.xpath("//th[@role='columnheader'][1]")).click();
		
		//capture all webelements into list
		List<WebElement> elementList = driver.findElements(By.xpath("//tr/td[1]"));
		
		//Capture text of all webelements into new(original)List
		List<String> originalList = elementList.stream().map(s->s.getText()).collect(Collectors.toList());
		
		//sort the original list
		List<String> sortedList = originalList.stream().sorted().collect(Collectors.toList());
		
		//Compare the two list
		
		Assert.assertTrue(originalList.equals(sortedList));
		
		//Custom Selenium Method
		//Scan the name column with get Text-> Beans->print the price of Bean
		
		List<String> price =elementList.stream().filter(s->s.getText().contains("Beans")).
				map(s->getVeggiesPrice(s)).collect(Collectors.toList());
		price.forEach(a->System.out.println(a));
		
		//Pagination
		
		List<String>prices; 
        do
        {
        	List<WebElement> row = driver.findElements(By.xpath("//tr/td[1]"));
	        prices =row.stream().filter(s->s.getText().contains("Rice")).
				map(s->getVeggiesPrice(s)).collect(Collectors.toList());
		prices.forEach(a->System.out.println(a));
		
		if(prices.size()<1)
		{
			driver.findElement(By.cssSelector("[aria-label='Next']")).click();
		}
        }
        while(prices.size()<1);
		
		
		
		
	}

	private static String getVeggiesPrice(WebElement s) {
		// TODO Auto-generated method stub
		String price = s.findElement(By.xpath("following-sibling::td")).getText();
		return price;
	}

}

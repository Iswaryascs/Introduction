import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;

public class UpdatedDropDown {

	public static void main(String[] args) {

//Selenium Manager
		
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		
        driver.findElement(By.id("divpaxinfo")).click();
        System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
        //assertion
        Assert.assertTrue(driver.findElement(By.id("divpaxinfo")).isDisplayed());
        
		/*
		 * int i=1; while(i<5) { driver.findElement(By.id("hrefIncAdt")).click(); i++;//4 times
		 * 
		 * }
		 */
        
        //For Loop
        for (int i=1;i<5;i++)
        {
        	driver.findElement(By.id("hrefIncAdt")).click();
        }
        driver.findElement(By.id("btnclosepaxoption")).click();
        System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
        Assert.assertEquals(driver.findElement(By.id("divpaxinfo")).getText(), "5 Adult");
        System.out.println();
        
        //Enable
        
        //System.out.println(driver.findElement(By.name("ctl00$mainContent$view_date2")).isEnabled());
        System.out.println(driver.findElement(By.id("Div1")).getDomAttribute("style"));
        driver.findElement(By.cssSelector("#ctl00_mainContent_rbtnl_Trip_1")).click();
        System.out.println(driver.findElement(By.id("Div1")).getDomAttribute("style"));
        if(driver.findElement(By.id("Div1")).getDomAttribute("style").contains("1"))
        {
        	System.out.println("It's Enabled");
        	Assert.assertTrue(true);
        }
        else
        {
        	System.out.println("Not Enabled");
        	Assert.assertTrue(false);
        }
        
	}

}

package initialization;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;


public class Pageload {

   protected WebDriver driver;
	@BeforeMethod
	
	public void openpage() throws InterruptedException{
		 driver = new ChromeDriver();
		 System.out.println("Opening the webpage");
		 driver.get("https://academybugs.com/");
		 System.out.println("Website to full screen");
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	@AfterMethod
	
	public void closepage()
	{
    if(driver!=null)
     {	
    	driver.quit();
      System.out.println("Page closed");
		
	}
	
   }
}
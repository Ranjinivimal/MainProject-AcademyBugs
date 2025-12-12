package pages;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Homepage {
	
	private WebDriver driver;
	
	
	private By PageTitlelink=By.xpath("//a[normalize-space()='AcademyBugs.com']");
	private String PageTitle="AcademyBugs.com – Academy Bugs";
	private By Page1link=By.xpath("//a[normalize-space()='Examples of Bugs']");
	private String Page1="https://academybugs.com/";
	private By Page2link=By.xpath("//a[normalize-space()='Types of Bugs']");
	private String Page2="https://academybugs.com/types/";
	private By Page3link=By.xpath("//a[normalize-space()='Find Bugs']");
	private String Page3="https://academybugs.com/find-bugs/";
	private By Page4link=By.xpath("//a[normalize-space()='Report Bugs']");
	private String Page4="https://academybugs.com/report-bugs/";
	private By helpTutorial=By.xpath("//i[@class='fas fa-question-circle tour-question-mark']");
	private By Tourtip=By.xpath("//button[normalize-space()='Start']"); 
	private By Tourtipclose=By.xpath("//div[@id='TourTip0']//button[@type='button'][normalize-space()='×']");
	private By Tile1=By.xpath("//p[@class='example-tile-subtext'][contains(text(),'Many websites have buttons for sharing information')]");
	private By Tile2=By.xpath("//p[contains(text(),'Users should be able to send a message when clicki')]");
	private By Tile3=By.xpath("//p[contains(text(),'Video players should quickly buffer and play video')]");
	private By Tile4=By.xpath("//h5[normalize-space()='Articles show an error page']");
	private By Tile5=By.xpath("//*[@id=\"sq-content\"]/div/section/div/a[5]/div/div/p[2]"); //a[5]//div[1]//div[1]//p[1]//*[@id="sq-content"]/div/section/div/a[5]/div/div/p[2]
	private By Tile6=By.xpath("//*[@id=\"sq-content\"]/div/section/div/a[6]/div/div/p[1]");//*[@id="sq-content"]/div/section/div/a[6]/div/div/p[1]
	private By uTestAcademylink=By.xpath("//img[@alt='uTest']");
	private String academyurl="https://www.utest.com/academy";
	private By TCLink=By.xpath("//a[normalize-space()='Terms & Conditions']");
	private String TCurl="https://www.utest.com/terms-and-conditions";
	private By PPLink=By.xpath("//a[normalize-space()='Privacy Policy']");
	private String PPurl="https://www.utest.com/privacy-policy";
	private By Tile1Bug1=By.xpath("//b[normalize-space()='Articles List']");//b[normalize-space()='Articles List']
	private String Tile1Bug1url="https://academybugs.com/articles/";
	private By Tile2Bug2=By.xpath("//b[normalize-space()='Contact Us Form']");
	private String Tile2Bug2url="https://academybugs.com/contact-us-form/";
	private By Tile3Bug3=By.xpath("//b[normalize-space()='Latest news page']");
	private String Tile3Bug3url="https://academybugs.com/latest-news/";
	private By Tile4Bug4=By.xpath("//b[normalize-space()='Articles list']");
	private String Tile4Bug4url="https://academybugs.com/articles/";
	private By Tile5Bug5=By.xpath("//b[normalize-space()='Product Details Page']");//*[@id="popmake-4434"]/div/div/ol/li[1]/a//*[@id="popmake-4434"]/div/div/ol/li[1]/a
	//private String Tile5Bug5url="https://academybugs.com/store/dnk-yellow-shoes/?single";	
	private By Tile6Bug6=By.xpath("//b[normalize-space()='Table Reservation form']");
	private String Tile6Bug6url="https://academybugs.com/my-bookings/";
	
	
	
			
public Homepage(WebDriver driver)
{
	this.driver=driver;
	
}

public void headercheck() throws InterruptedException
{
	System.out.println("Header Check Module Activated..");
	//Thread.sleep(4000);
	//checking the pagetitle
	System.out.println("Checking the Pagetitle");
	driver.findElement(Tourtipclose).click();
	driver.findElement(PageTitlelink).click();
	
	String Page=driver.getTitle();
	//System.out.println(Page);
	if(Page.equals(PageTitle))
		System.out.println(PageTitle+" opened through main header link");
	else System.out.println("The header link is not working");
	
	//checking the naviagtion to pages
//page1
	System.out.println("Checking naviagtion to main page-Page1-Examples of Bugs");
driver.findElement(Page1link).click();
String header1=driver.getCurrentUrl();
if(header1.equals(Page1))
	System.out.println("Navigated to page1 and the page title is: "+ driver.getTitle());
else
	System.out.println("Link is not working");
//page2
System.out.println("Checking naviagtion to Page2-Types of Bugs");
driver.findElement(Page2link).click();
String header2=driver.getCurrentUrl();
if(header2.equals(Page2))
	System.out.println("Navigated to page2"+"and the page title is: "+ driver.getTitle());
else
	System.out.println("Link is not working");
//page3
System.out.println("Checking naviagtion to Page3-Find Bugs");
driver.findElement(Page3link).click();
String header3=driver.getCurrentUrl();
if(header3.equals(Page3))
	System.out.println("Navigated to page3"+"and the page title is: "+ driver.getTitle());
else
	System.out.println("Link is not working");
//page4
System.out.println("Checking naviagtion to Page4 -Report Bugs");
driver.findElement(Page4link).click();
String header4=driver.getCurrentUrl();
if(header4.equals(Page4))
	System.out.println("Navigated to page4"+"and the page title is: "+ driver.getTitle());
else
	System.out.println("Link is not working");
//Tutorial
System.out.println("Checking the Tutorial/Help button");
driver.findElement(helpTutorial).click();
driver.findElement(Tourtip).click();
System.out.println("Help Button is activated "+" and the page title is: "+ driver.getTitle());
System.out.println("Header check module successfully completed..");





	
}
public void footercheck() {
	System.out.println("Footer check test module activated..");
	//footer1
	driver.findElement(Tourtipclose).click();
	driver.findElement(uTestAcademylink).click();
	String footer1=driver.getCurrentUrl();
	if(footer1.equals(academyurl))
		System.out.println("Clicked Footer element 1 and Navigated correctly to the  academy page");
	else System.out.println("The link is not working");
	driver.navigate().back();
	//footer2
	driver.findElement(TCLink).click();
	String footer2=driver.getCurrentUrl();
	
	if(footer2.equals(TCurl))
		System.out.println("Clicked Footer element 2 and Navigated correctly Terms and conditions  page");
	else System.out.println("The link is not working");
	driver.navigate().back();
	//footer3
	driver.findElement(PPLink).click();
    String footer3=driver.getCurrentUrl();
	
	if(footer3.equals(PPurl))
		System.out.println("Clicked Footer element 3 and Navigated correctly  to Privacy policy page");
	else System.out.println("The link is not working");
	driver.navigate().back();
	
}
public void homepageelementscheck() throws InterruptedException
{
	System.out.println("Homepage Elements test module activated..");
	driver.findElement(Tourtipclose).click();
	//Tile1
	System.out.println("Checking Tile1");
	String mainwindow=driver.getWindowHandle();
   driver.findElement(Tile1).click();
	
	//Thread.sleep(3000);
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	wait.until(ExpectedConditions.elementToBeClickable(Tile1Bug1));
	WebElement Message1=driver.findElement(By.xpath("//*[@id=\"sq-content\"]/div/section/div/a[1]/div/div/p[2]"));
	String Msg1=Message1.getText();
	System.out.println("The Example Bug we are encountering is "+Msg1);
	
	driver.findElement(Tile1Bug1).click();

	
	Set<String> allwindows=driver.getWindowHandles();
	for(String window:allwindows)
		if(!window.equals(mainwindow))
	driver.switchTo().window(window);
	String Tile1url=driver.getCurrentUrl();
	System.out.println("The driver is in page "+Tile1url);
	if(Tile1url.equals(Tile1Bug1url))
	{
		System.out.println("New article page is opened and we encounter the first bug in this");
		System.out.println("Checking the social media links");
		//driver.navigate().to("https://academybugs.com/articles/");
		//facebook
		driver.findElement(By.xpath("//article[@id='post-86']//a[@id='square-share-a1']")).click();
		
		
		String newurl=driver.getCurrentUrl();
		if(newurl.equals(Tile1url))
			System.out.println("Facebook Social media icons are not active");
		else
			System.out.println("Facebook page opened");
		//twitter
		driver.findElement(By.xpath("//article[@id='post-86']//a[@id='square-share-a2']")).click();
		String newurl1=driver.getCurrentUrl();
		//System.out.println(newurl1);
		if(newurl1.equals(Tile1url))
			System.out.println("Twitter Social media icons are not active");
		else
			System.out.println("Twitter page opened");
		//pinterest
		driver.findElement(By.xpath("//article[@id='post-86']//i[@class='fa fa-pinterest-p']")).click();
		String newurl2=driver.getCurrentUrl();
		if(newurl2.equals(Tile1url))
			System.out.println("Pinterest Social media icons are not active");
		else
			System.out.println("Pinterest page opened");
		//email
		driver.findElement(By.xpath("//article[@id='post-86']//i[@class='fa fa-envelope']")).click();
		String newurl3=driver.getCurrentUrl();
		if(newurl3.equals(Tile1url))
			System.out.println("Email-Social media icons are not active");
		else
			System.out.println("Email page opened");
		driver.close();
		driver.switchTo().window(mainwindow);
		driver.findElement(By.xpath("//div[@id='popmake-4434']//button[@aria-label='Close'][normalize-space()='×']")).click();
		
		
		
	}
	else System.out.println("Page not opened correctly");
	
	//Tile2
	System.out.println("Checking Tile2");
	//Thread.sleep(3000);
	
	driver.findElement(Tile2).click();
	Thread.sleep(3000);
	//String mainwindow1=driver.getWindowHandle();
	driver.findElement(Tile2Bug2).click();
	Set<String> allwindows1=driver.getWindowHandles();
	for(String window1:allwindows1)
		if(!window1.equals(mainwindow))
	driver.switchTo().window(window1);
	String Tile2url=driver.getCurrentUrl();
	System.out.println("The driver is in page "+Tile2url);
	if(Tile2url.equals(Tile2Bug2url))
	{
		System.out.println("New contact form page is opned and we encounter the next bug in this");
		System.out.println("Checking the contact form submission error");
		driver.findElement(By.xpath("//input[@id='first_name']")).sendKeys("Ranjini");
		driver.findElement(By.xpath("//input[@placeholder='Last Name']")).sendKeys("Vimal");
		driver.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("test@gmail.com");
		driver.findElement(By.xpath("//input[@placeholder='Subject']")).sendKeys("Query");
		driver.findElement(By.xpath("//textarea[@id='input-message']")).sendKeys("Bug Report");
		driver.findElement(By.xpath("//button[@id='submit-contact-form']")).click();
		String curl=driver.getCurrentUrl();
		if(curl.equals(Tile2url))
		{
			System.out.println("The contact form is not submitted");
		}
		else
			System.out.println("Form submitted successfully");	
	
}else
	System.out.println("Error encountered");
	driver.close();
	driver.switchTo().window(mainwindow);
	driver.findElement(By.xpath("//div[@id='popmake-4434']//button[@aria-label='Close'][normalize-space()='×']")).click();

//Tile3
	System.out.println("Checking Tile3");
driver.findElement(Tile3).click();
Thread.sleep(3000);
driver.findElement(Tile3Bug3).click();
Set<String> allwindows2=driver.getWindowHandles();
for(String window2:allwindows2)
	if(!window2.equals(mainwindow))
driver.switchTo().window(window2);
String Tile3url=driver.getCurrentUrl();
if(Tile3url.equals(Tile3Bug3url)) {
	
  System.out.println("Tile3 is is opened and video link is given in the pop up");
	System.out.println("Video player page is opened");

	List<WebElement> videoContainers = driver.findElements(By.className("plyr"));
	int Videosinthispage=videoContainers.size();
	System.out.println("videos to be played "+ Videosinthispage);
if (Videosinthispage >= 4) {
        
        // 2. Identify the individual video player elements
      // WebElement firstVideo = videoContainers.get(0);
        WebElement secondVideo = videoContainers.get(1);
        WebElement thirdVideo = videoContainers.get(2);
      //  WebElement fourthVideo = videoContainers.get(3);

        System.out.println("Successfully identified the 4 video players.");

        System.out.println("Attempting to click the Play button on the 2nd video...");
        
        WebElement secondVideoPlayButton = secondVideo.findElement(
            By.cssSelector("button[data-plyr='play']")
        );
        
        secondVideoPlayButton.click();
        System.out.println("Clicked play on the 2nd video.");
        Thread.sleep(5000);
        Thread.sleep(5000);
        System.out.println("Attempting to click the Play button on the 3rd video...");
        
        WebElement thirdVideoPlayButton = thirdVideo.findElement(
            By.cssSelector("button[data-plyr='play']")
        );
        
        thirdVideoPlayButton.click();
        System.out.println("Clicked play on the 3rd video.");
        Thread.sleep(5000);
    } else {
        System.out.println("Error: Expected 4 videos, but only found " + Videosinthispage);
    }
}

System.out.println("Videos are not playing properly in this page");
driver.close();
driver.switchTo().window(mainwindow);
driver.findElement(By.xpath("//div[@id='popmake-4434']//button[@aria-label='Close'][normalize-space()='×']")).click();


//Tile4
System.out.println("Checking Tile4");
driver.findElement(Tile4).click();
Thread.sleep(2000);
driver.findElement(Tile4Bug4).click();
Set<String> allwindows4=driver.getWindowHandles();

for(String window4:allwindows4)
	if(!window4.equals(mainwindow)) {
		driver.switchTo().window(window4);
	}
String Tile4url=driver.getCurrentUrl();
if(Tile4url.equals(Tile4Bug4url)) {
	System.out.println("Tile4 is is opened and next bug is encountered");
	System.out.println("Article  page is opened");
	driver.findElement(By.xpath("//article[@id='post-86']//a[normalize-space()='Read More']")).click();
	String ctitle=driver.getTitle();
	if(ctitle.equals("Page not found – AcademyBugs.com")) {
		System.out.println("The read more button of the article page is not working");
		
	}else
		System.out.println("No error encountered");
	driver.close();
	driver.switchTo().window(mainwindow);
	driver.findElement(By.xpath("//div[@id='popmake-4434']//button[@aria-label='Close'][normalize-space()='×']")).click();
	
	
}
	

//Tile5
System.out.println("Checking Tile5");
driver.findElement(Tile5).click();
Thread.sleep(2000);
driver.findElement(Tile5Bug5).click();
Set<String> allwindow5=driver.getWindowHandles();
for(String window5:allwindow5)
{
	if(!window5.equals(mainwindow)) {
		driver.switchTo().window(window5);
		System.out.println(driver.getCurrentUrl());
		driver.findElement(By.xpath("//input[@name='ec_search']")).sendKeys("shoes");
		driver.findElement(By.xpath("//input[@value='Search']")).click();
		String ctitle5=driver.getTitle();
		if(ctitle5.contains("Page not found – AcademyBugs.com"))
			System.out.println("The search botton of the landing page is not working");
		else
			System.out.println("No error encountered");
		driver.close();
	}
}
driver.switchTo().window(mainwindow);
driver.findElement(By.xpath("//div[@id='popmake-4434']//button[@aria-label='Close'][normalize-space()='×']")).click();


//Tile6
System.out.println("Checking Tile6");
driver.findElement(Tile6).click();
Thread.sleep(2000);
driver.findElement(Tile6Bug6).click();
Set<String> allwindow6=driver.getWindowHandles();
for(String window6:allwindow6) {
	if(!window6.equals(mainwindow))
	{
		driver.switchTo().window(window6);
		String curl=driver.getCurrentUrl();
		if(curl.equals(Tile6Bug6url)) {
			System.out.println("Booking page opened and is ready to accept the details");
			
		}
		else
			System.out.println("Some error encountered while opening the booking page");
		
		driver.findElement(By.xpath("//*[@id=\"rtb-date\"]")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//div[@aria-label='December 25, 2025']")).click();
		Thread.sleep(3000);
		
		
		driver.findElement(By.xpath("//*[@id=\"rtb-time\"]")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//li[text()='7:30 AM']")).click();
		Thread.sleep(3000);
		
		WebElement Drop=driver.findElement(By.xpath("//select[@id='rtb-party']"));
		Select select = new Select(Drop);
		String visibleText = "5"; 
        select.selectByVisibleText(visibleText);
        driver.findElement(By.xpath("//input[@id='rtb-name']")).sendKeys("Ranjini");
        driver.findElement(By.xpath("//input[@id='rtb-email']")).sendKeys("tester@testemail.com");
        driver.findElement(By.xpath("//input[@id='rtb-phone']")).sendKeys("12345");
        driver.findElement(By.xpath("//a[normalize-space()='Add a Message']")).click();
        driver.findElement(By.xpath("//textarea[@id='rtb-message']")).sendKeys("Testing");
        driver.findElement(By.xpath("//button[@id='academy-booking-submit']")).click();
        String newcurl=driver.getCurrentUrl();
        if(newcurl.equals(curl)){
        	System.out.println("No booking confirmation received ,Page remains the same and error encountered");
        	Thread.sleep(3000);
        }
        else
        	System.out.println("No error encountered");
        
	}
}
driver.switchTo().window(mainwindow);
driver.findElement(By.xpath("//div[@id='popmake-4434']//button[@aria-label='Close'][normalize-space()='×']")).click();

}
}







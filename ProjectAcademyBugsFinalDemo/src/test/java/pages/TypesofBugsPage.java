package pages;

import java.io.File;
import java.io.IOException;
import java.util.NoSuchElementException;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class TypesofBugsPage {
	private WebDriver driver;
	private By Entry=By.xpath("//a[normalize-space()='Types of Bugs']");
	
	private By Tile1=By.xpath("//h5[normalize-space()='Functional']");
	private By Tourtipclose=By.xpath("//div[@id='TourTip0']//button[@type='button'][normalize-space()='×']");
	private By Tile2=By.xpath("//a[2]//div[1]//div[1]");
	private By Tile3=By.xpath("//h5[@class='types-of-bugs-tile-heading'][normalize-space()='Content']");
	private By Tile4=By.xpath("//a[4]//div[1]//div[1]//p[1]");
	private By Tile5=By.xpath("//a[@class='types-of-bugs-tile-div']//h5[@class='types-of-bugs-tile-heading'][normalize-space()='Crash']");
	


public TypesofBugsPage(WebDriver driver) {
	this.driver=driver;
	

}
public void testbugs() throws InterruptedException, IOException
{
	driver.findElement(Tourtipclose).click();
	driver.findElement(Entry).click();
	//String mainwindow=driver.getWindowHandle();
	driver.findElement(Tile1).click();
	
	System.out.println("Tile1-Functional Bug type checking");
	Thread.sleep(3000);
	functionalbugs();
	System.out.println("Tile2-Visual Bug type checking");
	
	driver.findElement(Tile2).click();
	Thread.sleep(3000);
	visualbugs();
	System.out.println("Tile3-Content Bug type checking");
	
	driver.findElement(Tile3).click();
	Thread.sleep(3000);
	contentbugs();
	System.out.println("Tile4-Content Bug type checking");
	
	driver.findElement(Tile4).click();
	Thread.sleep(3000);
	performancebugs();
	System.out.println("Tile5-Content Bug type checking");
	
	driver.findElement(Tile5).click();
	Thread.sleep(3000);
	crashbugs();
	System.out.println("The Type of Bugs page is tested automatically and the bugs are validated");
	
	
	
}
private void crashbugs() throws IOException {
	
	driver.findElement(By.xpath("//b[normalize-space()='What We Offer']")).click();
	String mainwindow=driver.getWindowHandle();
	Set<String> allwindows=driver.getWindowHandles();
	for(String window:allwindows)
		if(!window.equals(mainwindow))
	driver.switchTo().window(window);
	String curl=driver.getCurrentUrl();
	String testurl="https://academybugs.com/what-we-offer/";
	if(curl.equals(testurl))
		System.out.println("What we offer page is loaded");
	else
		System.out.println("Error loading the page");
	driver.findElement(By.xpath("//a[@class='what-we-offer-pagination-link'][normalize-space()='2']")).click();
	//driver.findElement(By.xpath("//div[@class='academy-crash-overlay-bug']")).click();
	
	try {
	  		driver.findElement(By.xpath("//a[@href='https://academy-test.com/types-of-bugs/']//div[@class='what-we-offer-img-wrapper']//img[@class='wp-image-1443']")).click();

	} catch (NoSuchElementException e) {
	    	    System.err.println("Element not found! Error Message: " + e.getMessage());
	} catch (Exception e) {
		System.out.println("The error encountered is :");
	    System.err.println("An unexpected error occurred: " + e.getMessage());
	}
	
	System.out.println("Visual confirmation of the page crash is made and no elements of the page is responsive");
	File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	String folderpath="C:\\Users\\vedav\\OneDrive\\Desktop\\Ranjini's Documents\\Selenium Screenshots";
	File dest=new File(folderpath+"\\Main Project-AcademyBugs\\TypesofBugsPage\\crashbug.png");
	FileUtils.copyFile(src,dest);
	driver.switchTo().window(mainwindow);

	driver.findElement(By.xpath("//div[@id='popmake-4454']//button[@aria-label='Close'][normalize-space()='×']")).click();
	
}
private void performancebugs() throws InterruptedException, IOException {
	driver.findElement(By.xpath("//b[normalize-space()='Request a Quote']")).click();
	String mainwindow=driver.getWindowHandle();
	Set<String> allwindows=driver.getWindowHandles();
	for(String window:allwindows)
		if(!window.equals(mainwindow))
	driver.switchTo().window(window);
	String curl=driver.getCurrentUrl();
	String testurl="https://academybugs.com/request-a-quote/";
	if(curl.equals(testurl))
		System.out.println("Request to quote page loading");
	else
		System.out.println("Error loading the page");
	Thread.sleep(5000);
	System.out.println("Visual confirmation of performance bug is made and its taking forever to load the page");
	File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	String folderpath="C:\\Users\\vedav\\OneDrive\\Desktop\\Ranjini's Documents\\Selenium Screenshots";
	File dest=new File(folderpath+"\\Main Project-AcademyBugs\\TypesofBugsPage\\performancebug.png");
	FileUtils.copyFile(src,dest);
	
		driver.switchTo().window(mainwindow);

		driver.findElement(By.xpath("//div[@id='popmake-4454']//button[@aria-label='Close'][normalize-space()='×']")).click();
		
	
}
private void contentbugs() throws IOException {
	driver.findElement(By.xpath("//b[normalize-space()='Frequently Asked Questions']")).click();
	String mainwindow=driver.getWindowHandle();
	Set<String> allwindows=driver.getWindowHandles();
	for(String window:allwindows)
		if(!window.equals(mainwindow))
	driver.switchTo().window(window);
	String curl=driver.getCurrentUrl();
	String FAQurl="https://academybugs.com/frequently-asked-questions/";
	if(curl.equals(FAQurl))
		System.out.println("Reached the FAQ page and visual confirmation of the bug is made");
	else
		System.out.println("Some error occured");
	File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	String folderpath="C:\\Users\\vedav\\OneDrive\\Desktop\\Ranjini's Documents\\Selenium Screenshots";
	File dest=new File(folderpath+"\\Main Project-AcademyBugs\\TypesofBugsPage\\contentbug.png");
	FileUtils.copyFile(src,dest);
	
	driver.switchTo().window(mainwindow);

	driver.findElement(By.xpath("//div[@id='popmake-4454']//button[@aria-label='Close'][normalize-space()='×']")).click();
	
	
}
private void visualbugs() throws InterruptedException, IOException {
driver.findElement(By.xpath("//b[normalize-space()='Articles']")).click();
String mainwindow=driver.getWindowHandle();
Set<String> allwindows=driver.getWindowHandles();
for(String window:allwindows)
	if(!window.equals(mainwindow))
driver.switchTo().window(window);
JavascriptExecutor js = (JavascriptExecutor) driver;


js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
Thread.sleep(3000);
System.out.println("Visual confrimation is made regarding the error");
File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
String folderpath="C:\\Users\\vedav\\OneDrive\\Desktop\\Ranjini's Documents\\Selenium Screenshots";
File dest=new File(folderpath+"\\Main Project-AcademyBugs\\TypesofBugsPage\\visualbug.png");
FileUtils.copyFile(src,dest);

driver.switchTo().window(mainwindow);

driver.findElement(By.xpath("//div[@id='popmake-4454']//button[@aria-label='Close'][normalize-space()='×']")).click();


	
}
private void functionalbugs() {
	driver.findElement(By.xpath("//*[@id=\"fn_bug\"]")).click();
	
	
	
	String mainwindow=driver.getWindowHandle();
	Set<String> allwindows=driver.getWindowHandles();
	for(String window:allwindows)
		if(!window.equals(mainwindow))
	driver.switchTo().window(window);
	String curl=driver.getCurrentUrl();
	System.out.println(curl);
	
	driver.findElement(By.xpath("//a[@class='utest-contact-button']")).click();
	String testurl=driver.getCurrentUrl();
	System.out.println(testurl);
	
	if(testurl.contains(curl))
		System.out.println("Workflow failures producing an unexpected or illogical application behavior where the actual result differs from the expected result.");
	else
		System.out.println("The page navigated to Apply Now");
	driver.switchTo().window(mainwindow);
	
	driver.findElement(By.xpath("//div[@id='popmake-4454']//button[@aria-label='Close'][normalize-space()='×']")).click();
	
}
}

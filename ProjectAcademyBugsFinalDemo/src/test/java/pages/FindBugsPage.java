package pages;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FindBugsPage {
	
	private WebDriver driver;
	private By Tourtipclose=By.xpath("//div[@id='TourTip0']//button[@type='button'][normalize-space()='×']");
	private By Findbugspage=By.xpath("//a[normalize-space()='Find Bugs']");
	private By bug1demo=By.xpath("//div[@id='ec_product_image_effect_4281370']//a[@class='ec_image_link_cover']");
	
	
	


public FindBugsPage(WebDriver driver) {
	this.driver=driver;
	
}
public void screenshotcall(String FolderName,String FileName) throws IOException {
	File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	String folderpath="C:\\Users\\vedav\\eclipse-workspace\\ProjectAcademyBugsFinalDemo\\target";
	File dest=new File(folderpath+"\\Main Project-AcademyBugs\\"+FolderName+"\\"+FileName+".png");
	FileUtils.copyFile(src,dest);
}
//Bug1
public void demo1() throws IOException, InterruptedException
{
	driver.findElement(Tourtipclose).click();
	driver.findElement(Findbugspage).click();
	//String mainwindow=driver.getWindowHandle();
	
	driver.findElement(bug1demo).click();

	System.out.println("Demo of bug1 done and screenshot is taken for confirmation");
	screenshotcall("FindBugsPage_Bug1","FindBugs1.png");
	

	System.out.println("Bug1 identified and confirmed");

}
//Bug2_Positive Testcase
public void demo2() throws IOException, InterruptedException {
	driver.findElement(Tourtipclose).click();
	driver.findElement(Findbugspage).click();
	
	driver.findElement(By.xpath("//*[@id=\"ec_product_page\"]/div[1]/span[1]/a[3]")).click();
	System.out.println("Demo of bug2(positive testcase) done and screenshot is taken for confirmation");
	screenshotcall("FindBugsPage_Bug2_Positive Testcase","1.FindBugs2.png");
	
	By overlayLocator = By.className("academy-bug-overlay");
	
	//driver.findElement(Findbugspage).click();
	//Thread.sleep(5000);
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
	wait.until(ExpectedConditions.invisibilityOf(driver.findElement(overlayLocator)));
	Thread.sleep(5000);
	By errorlog=By.xpath("//*[@id=\"bug-popup\"]");
	wait.until(ExpectedConditions.presenceOfElementLocated(errorlog));
	screenshotcall("FindBugsPage_Bug2_Positive Testcase","2.FindBugs2message.png");
	
	WebElement CrashLog=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[2]/label[5]"));
	JavascriptExecutor js1=(JavascriptExecutor)driver;
	js1.executeScript("arguments[0].click()",CrashLog);
	WebElement CrashLog1=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[3]/label[4]"));
	JavascriptExecutor js=(JavascriptExecutor)driver;
	js.executeScript("arguments[0].click()",CrashLog1);
	screenshotcall("FindBugsPage_Bug2_Positive Testcase","3.LogofBug2.png");
	
	driver.findElement(By.xpath("//*[@id=\"submit-popup\"]")).click();
	System.out.println("The crash bug has been identified and logged accordingly");
	wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//*[@id=\"result-popup\"]"))));
	driver.findElement(By.xpath("//*[@id=\"view-report\"]")).click();
	Thread.sleep(2000);
	screenshotcall("FindBugsPage_Bug2_Positive Testcase","4.Bug2Report.png");
	
	
}
//Bug2-Negative Testcase
public void demo2b() throws IOException, InterruptedException
{
	driver.findElement(Tourtipclose).click();
	driver.findElement(Findbugspage).click();
	
	driver.findElement(By.xpath("//*[@id=\"ec_product_page\"]/div[1]/span[1]/a[3]")).click();
	System.out.println("Demo of bug2 (Negative testcase)done and screenshot is taken for confirmation");
	screenshotcall("FindBugsPage_Bug2_Negative Testcase","1.FindBugs2.png");
	
	By overlayLocator = By.className("academy-bug-overlay");
	
	
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
	wait.until(ExpectedConditions.invisibilityOf(driver.findElement(overlayLocator)));
	Thread.sleep(5000);
	By errorlog=By.xpath("//*[@id=\"bug-popup\"]");
	wait.until(ExpectedConditions.presenceOfElementLocated(errorlog));
	screenshotcall("FindBugsPage_Bug2_Negative Testcase","2.FindBugs2message.png");
	
	WebElement CrashLog=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[2]/label[1]/input"));
	JavascriptExecutor js1=(JavascriptExecutor)driver;
	js1.executeScript("arguments[0].click()",CrashLog);
	WebElement CrashLog1=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[3]/label[1]/input"));
	JavascriptExecutor js=(JavascriptExecutor)driver;
	js.executeScript("arguments[0].click()",CrashLog1);
	screenshotcall("FindBugsPage_Bug2_Negative Testcase","3.CrashlogBug2.png");
	
	
	driver.findElement(By.xpath("//*[@id=\"submit-popup\"]")).click();
	Thread.sleep(2000);
	screenshotcall("FindBugsPage_Bug2_Positive Testcase","4.Bug2Report.png");
	System.out.println("The crash bug has been identified and negative test case has been checked");
}
//Bug3
public void demo3() throws IOException, InterruptedException
{
	driver.findElement(Tourtipclose).click();
	driver.findElement(Findbugspage).click();
	driver.findElement(By.xpath("//*[@id=\"ec_product_image_effect_4881370\"]/a")).click();
	Select currencydropdown=new Select(driver.findElement(By.xpath("//*[@id=\"ec_currency_conversion\"]")));
	currencydropdown.selectByIndex(1);
	screenshotcall("FindBugsPage_Bug3","1.FindBugs3.png");

	
	
	
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
	wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//*[@id=\"bugreportPopup\"]/div"))));
	
	Thread.sleep(5000);
	screenshotcall("FindBugsPage_Bug3","2.Bug3Report");
	
	System.out.println("Demo of bug3 done and screenshot is taken for confirmation");
	
}
//Bug4_Positive Testcase

public void demo4() throws IOException, InterruptedException
{
	driver.findElement(Tourtipclose).click();
	driver.findElement(Findbugspage).click();
	driver.findElement(By.xpath("//*[@id=\"ec_product_image_effect_4881370\"]/a")).click();
	WebElement signinbtn = driver.findElement(By.xpath("//*[@id=\"login-from-side-menu\"]/div[5]/button"));
	JavascriptExecutor js=(JavascriptExecutor)driver;
	js.executeScript("arguments[0].scrollIntoView();", signinbtn);
	signinbtn.click();
	screenshotcall("FindBugsPage_Bug4_Positive Testcase","1.FindBugs4.png");
	
	Thread.sleep(2000);
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
	wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//*[@id=\"bug-popup\"]"))));
	screenshotcall("FindBugsPage_Bug4_Positive Testcase","2.FindBugs4message.png");
	
	WebElement CrashLog=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[2]/label[2]/input"));
	JavascriptExecutor js1=(JavascriptExecutor)driver;
	js1.executeScript("arguments[0].click()",CrashLog);
	WebElement CrashLog1=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[3]/label[2]/input"));
	JavascriptExecutor js2=(JavascriptExecutor)driver;
	js2.executeScript("arguments[0].click()",CrashLog1);
	screenshotcall("FindBugsPage_Bug4_Positive Testcase","3.logofbug4.png");
	
	driver.findElement(By.xpath("//*[@id=\"submit-popup\"]")).click();
	System.out.println("The crash bug has been identified and logged accordingly");
	wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//*[@id=\"result-popup\"]"))));
	driver.findElement(By.xpath("//*[@id=\"view-report\"]")).click();
	Thread.sleep(2000);
	screenshotcall("FindBugsPage_Bug4_Positive Testcase","Bug4Report.png");

	
	System.out.println("Demo of bug4(Positive Testcase) done and screenshot is taken for confirmation");
    
}
//Bug4_Negtaive Testcase
public void demo4b() throws IOException, InterruptedException {
	driver.findElement(Tourtipclose).click();
	driver.findElement(Findbugspage).click();
	driver.findElement(By.xpath("//*[@id=\"ec_product_image_effect_4881370\"]/a")).click();
	WebElement signinbtn = driver.findElement(By.xpath("//*[@id=\"login-from-side-menu\"]/div[5]/button"));
	JavascriptExecutor js=(JavascriptExecutor)driver;
	js.executeScript("arguments[0].scrollIntoView();", signinbtn);
	signinbtn.click();
	screenshotcall("FindBugsPage_Bug4_Negative Testcase","1.FindBugs4.png");
	
	Thread.sleep(2000);
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
	wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//*[@id=\"bug-popup\"]"))));
	screenshotcall("FindBugsPage_Bug4_Negative Testcase","2.FindBugs4message.png");
	
	WebElement CrashLog=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[2]/label[1]/input"));
	JavascriptExecutor js1=(JavascriptExecutor)driver;
	js1.executeScript("arguments[0].click()",CrashLog);
	WebElement CrashLog1=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[3]/label[4]/input"));
	JavascriptExecutor js2=(JavascriptExecutor)driver;
	js2.executeScript("arguments[0].click()",CrashLog1);
	screenshotcall("FindBugsPage_Bug4_Negative Testcase","3.crashlogofbug4.png");
	
	driver.findElement(By.xpath("//*[@id=\"submit-popup\"]")).click();
    Thread.sleep(2000);
	
    screenshotcall("FindBugsPage_Bug4_Negative Testcase","4.Bug4Report.png");
	
	System.out.println("Demo of bug4(Negative Testcase) done and screenshot is taken for confirmation");
	
}
//Bug5
public void demo5() throws IOException, InterruptedException {
	driver.findElement(Tourtipclose).click();
	driver.findElement(Findbugspage).click();
	driver.findElement(By.xpath("//*[@id=\"ec_product_image_effect_4881370\"]/a")).click();
	WebElement signinbtn = driver.findElement(By.xpath("//*[@id=\"login-from-side-menu\"]/div[5]/button"));
	JavascriptExecutor js=(JavascriptExecutor)driver;
	js.executeScript("arguments[0].scrollIntoView();", signinbtn);
	driver.findElement(By.xpath("//*[@id=\"ec_account_login_widget_email\"]")).sendKeys("tester@testeremail.com");
	driver.findElement(By.xpath("//*[@id=\"ec_account_login_widget_password\"]")).sendKeys("NewTester");
	signinbtn.click();
	Thread.sleep(3000);
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
	wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//*[@id=\"bug-popup\"]"))));
	
	WebElement CrashLog=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[2]/label[2]/input"));
	JavascriptExecutor js1=(JavascriptExecutor)driver;
	js1.executeScript("arguments[0].click()",CrashLog);
	WebElement CrashLog1=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[3]/label[2]/input"));
	JavascriptExecutor js2=(JavascriptExecutor)driver;
	js2.executeScript("arguments[0].click()",CrashLog1);
	
	driver.findElement(By.xpath("//*[@id=\"submit-popup\"]")).click();
	System.out.println("The crash bug has been identified and logged accordingly");
	wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//*[@id=\"result-popup\"]"))));//*[@id="bugreportPopup"]/div/button
	driver.findElement(By.xpath("//*[@id=\"view-report\"]")).click();
	Thread.sleep(2000);
	driver.findElement(By.xpath("//*[@id=\"bugreportPopup\"]/div/button")).click();
	js.executeScript("arguments[0].scrollIntoView();", signinbtn);
	signinbtn.click();
	Thread.sleep(3000);
	driver.findElement(By.xpath("//*[@id=\"bugreportPopup\"]/div/button")).click();
	Thread.sleep(5000);
	WebElement signin=driver.findElement(By.xpath("//*[@id=\"post-1375\"]/div/section/div[1]/form/div[7]/button"));
	//wait.until(ExpectedConditions.presenceOfElementLocated((By) signin));
signin.click();

	
	System.out.println("Demo of bug5 done and screenshot is taken for confirmation");
	screenshotcall("FindBugsPage_Bug5","1.FindBug5.png");
	
	
	
}//Bug6
public void demo6() throws IOException, InterruptedException {
	driver.findElement(Tourtipclose).click();
	driver.findElement(Findbugspage).click();
	driver.findElement(By.xpath("//*[@id=\"ec_product_image_effect_4881370\"]/a")).click();
	WebElement signinbtn = driver.findElement(By.xpath("//*[@id=\"login-from-side-menu\"]/div[5]/button"));
	JavascriptExecutor js=(JavascriptExecutor)driver;
	js.executeScript("arguments[0].scrollIntoView();", signinbtn);
	driver.findElement(By.xpath("//*[@id=\"ec_account_login_widget_email\"]")).sendKeys("tester@yopmail.com");
	driver.findElement(By.xpath("//*[@id=\"ec_account_login_widget_password\"]")).sendKeys("Password@123");
	signinbtn.click();
	
	
	Thread.sleep(2000);
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
	wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//*[@id=\"bug-popup\"]"))));
	
	WebElement CrashLog=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[2]/label[2]/input"));
	JavascriptExecutor js1=(JavascriptExecutor)driver;
	js1.executeScript("arguments[0].click()",CrashLog);
	WebElement CrashLog1=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[3]/label[2]/input"));
	JavascriptExecutor js2=(JavascriptExecutor)driver;
	js2.executeScript("arguments[0].click()",CrashLog1);
	
	driver.findElement(By.xpath("//*[@id=\"submit-popup\"]")).click();
	System.out.println("The crash bug has been identified and logged accordingly");
	wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//*[@id=\"result-popup\"]"))));
	driver.findElement(By.xpath("//*[@id=\"view-report\"]")).click();
	Thread.sleep(2000);
	

	
	
	driver.findElement(By.xpath("//*[@id=\"bugreportPopup\"]/div/button")).click();
	
	
	signinbtn.click();
	
	Thread.sleep(5000);
	driver.findElement(By.xpath("//*[@id=\"bugreportPopup\"]/div/button")).click();
	wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"ec_account_dashboard\"]/div[2]/div[6]/span")));
	driver.findElement(By.xpath("//*[@id=\"ec_account_dashboard\"]/div[2]/div[6]/span")).click();
	screenshotcall("FindbugsPage_Bug6","1.FindBugs6");
	Thread.sleep(3000);
	
	
	WebElement Log=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[2]/label[4]/input"));
	JavascriptExecutor js7=(JavascriptExecutor)driver;
	js7.executeScript("arguments[0].click()",Log);
	WebElement Log1=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[3]/label[2]/input"));
	JavascriptExecutor js8=(JavascriptExecutor)driver;
	js8.executeScript("arguments[0].click()",Log1);
	screenshotcall("FindbugsPage_Bug6","2.LogofBug6");
	driver.findElement(By.xpath("//*[@id=\"submit-popup\"]")).click();
	System.out.println("The performnace bug has been identified and logged accordingly");
	wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//*[@id=\"result-popup\"]"))));
	driver.findElement(By.xpath("//*[@id=\"view-report\"]")).click();
	Thread.sleep(2000);
	

	screenshotcall("FindbugsPage_Bug6","3.Bug6Report");
	System.out.println("Demo of bug6(Positive Testcase) done and screenshot is taken for confirmation");
	driver.findElement(By.xpath("//*[@id=\"bugreportPopup\"]/div/button")).click();
	
	
}
//Bug7
public void demo7() throws InterruptedException, IOException {
	
	driver.findElement(Tourtipclose).click();
	driver.findElement(Findbugspage).click();
	driver.findElement(By.xpath("//*[@id=\"ec_product_image_effect_4481370\"]/a")).click();//*[@id="ec_product_image_effect_4481370"]/a
	Thread.sleep(3000);
	
	
	driver.findElement(By.xpath("//*[@id=\"post-1675\"]/div/section/div[1]/div[3]/form/div[9]/div[2]/input")).click();
	//*[@id="post-1675"]/div/section/div[1]/div[3]/form/div[9]/div[2]/input
	Thread.sleep(3000);
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
	//WebElement cartdelete=driver.findElement(By.xpath("//*[@id=\"ec_cartitem_delete_2111770\"]"));
	wait.until(ExpectedConditions.presenceOfElementLocated(By.className("ec_cartitem_delete")));
	driver.findElement(By.className("ec_cartitem_delete")).click();
	Thread.sleep(3000);
	//*[@id="ec_cartitem_delete_2111770"]
	
	wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"post-1374\"]/div/div/div[2]/a")));
	driver.findElement(By.xpath("//*[@id=\"post-1374\"]/div/div/div[2]/a")).click();
	//*[@id="post-1374"]/div/div/div[2]/a
	screenshotcall("FindbugsPage_Bug7","1.FindBugs7");
	Thread.sleep(3000);
	
	WebElement Log=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[2]/label[3]/input"));//*[@id="bug-popup"]/div[2]/label[3]/input
	JavascriptExecutor js7=(JavascriptExecutor)driver;
	js7.executeScript("arguments[0].click()",Log);
	WebElement Log1=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[3]/label[2]/input"));
	JavascriptExecutor js8=(JavascriptExecutor)driver;
	js8.executeScript("arguments[0].click()",Log1);
	screenshotcall("FindbugsPage_Bug7","2.LogofBug7");
	driver.findElement(By.xpath("//*[@id=\"submit-popup\"]")).click();
	System.out.println("The content bug has been identified and logged accordingly");
	wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//*[@id=\"result-popup\"]"))));
	driver.findElement(By.xpath("//*[@id=\"view-report\"]")).click();
	Thread.sleep(2000);
	

	screenshotcall("FindbugsPage_Bug7","3.Bug7Report");
	System.out.println("Demo of bug7(Positive Testcase) done and screenshot is taken for confirmation");
	driver.findElement(By.xpath("//*[@id=\"bugreportPopup\"]/div/button")).click();
	
	
}
//Bug8
public void demo8() throws IOException, InterruptedException {
	driver.findElement(Tourtipclose).click();
	driver.findElement(Findbugspage).click();
	driver.findElement(By.xpath("//*[@id=\"ec_product_image_effect_4481370\"]/a")).click();
	driver.findElement(By.xpath("//*[@id=\"post-1675\"]/div/section/div[1]/div[3]/div[3]/div[6]/a/img")).click();
	driver.findElement(By.xpath("//*[@id=\"post-1829\"]/div/p[1]/span")).click();
	screenshotcall("FindbugsPage_Bug8","1.FindBugs8");
	
	Thread.sleep(3000);
	WebElement Log=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[2]/label[4]/input"));
	JavascriptExecutor js7=(JavascriptExecutor)driver;
	js7.executeScript("arguments[0].click()",Log);
	WebElement Log1=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[3]/label[3]/input"));
	JavascriptExecutor js8=(JavascriptExecutor)driver;
	js8.executeScript("arguments[0].click()",Log1);
	screenshotcall("FindbugsPage_Bug8","2.LogofBug8");
	driver.findElement(By.xpath("//*[@id=\"submit-popup\"]")).click();
	System.out.println("The performance bug has been identified and logged accordingly");
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//*[@id=\"result-popup\"]"))));
	driver.findElement(By.xpath("//*[@id=\"view-report\"]")).click();
	Thread.sleep(2000);
	

	screenshotcall("FindbugsPage_Bug8","3.Bug8Report");
	System.out.println("Demo of bug8(Positive Testcase) done and screenshot is taken for confirmation");
	driver.findElement(By.xpath("//*[@id=\"bugreportPopup\"]/div/button")).click();
	
	
}
//Bug9
public void demo9() throws IOException, InterruptedException {
	
	driver.findElement(Tourtipclose).click();
	driver.findElement(Findbugspage).click();
	String mainwindow=driver.getWindowHandle();
	driver.findElement(By.xpath("//*[@id=\"ec_product_image_effect_4481370\"]/a")).click();
	driver.findElement(By.xpath("//*[@id=\"post-1675\"]/div/section/div[1]/div[3]/div[3]/div[2]/a/img")).click();
	screenshotcall("FindbugsPage_Bug9","1.Findbugs9");
	Thread.sleep(3000);
	
	
	Set<String> allwindows=driver.getWindowHandles();
	for(String window:allwindows)
		if(!window.equals(mainwindow))
			driver.switchTo().window(window);
	String Currentpage=driver.getTitle();
	if(Currentpage.equals("twitter.cointent"))
	{
		
		System.out.println("Error loading twitter account");
		screenshotcall("FindbugsPage_Bug9","2.TwitterErrorPage");
	}
	driver.switchTo().window(mainwindow);
	
	
	WebElement Log=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[2]/label[1]/input"));
	JavascriptExecutor js7=(JavascriptExecutor)driver;
	js7.executeScript("arguments[0].click()",Log);
	WebElement Log1=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[3]/label[4]/input"));
	JavascriptExecutor js8=(JavascriptExecutor)driver;
	js8.executeScript("arguments[0].click()",Log1);
	screenshotcall("FindbugsPage_Bug9","3.LogofBug9");
	driver.findElement(By.xpath("//*[@id=\"submit-popup\"]")).click();
	System.out.println("The functional bug has been identified and logged accordingly");
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//*[@id=\"result-popup\"]"))));
	driver.findElement(By.xpath("//*[@id=\"view-report\"]")).click();
	Thread.sleep(2000);
	

	screenshotcall("FindbugsPage_Bug9","4.Bug9Report");
	System.out.println("Demo of bug9(Positive Testcase) done and screenshot is taken for confirmation");
	driver.findElement(By.xpath("//*[@id=\"bugreportPopup\"]/div/button")).click();
	
	
}
//Bug10
public void demo10() throws IOException, InterruptedException {
	driver.findElement(Tourtipclose).click();
	driver.findElement(Findbugspage).click();
	driver.findElement(By.xpath("//*[@id=\"ec_product_image_effect_4481370\"]/a")).click();
	driver.findElement(By.xpath("//*[@id=\"comment\"]")).sendKeys("Testing Comment");
	driver.findElement(By.xpath("//*[@id=\"author\"]")).sendKeys("Tester");
	driver.findElement(By.xpath("//*[@id=\"email\"]")).sendKeys("tester@yopmail.com");
	driver.findElement(By.xpath("//*[@id=\"submit\"]")).click();
	screenshotcall("FindbugsPage_Bug10","1.Findbugs10");
	
	
   //By overlayLocator = By.className("academy-bug-overlay");/
	
	
	Thread.sleep(5000);
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
	//wait.until(ExpectedConditions.invisibilityOf(driver.findElement(overlayLocator)));
	//Thread.sleep(5000);
	By errorlog=By.xpath("//*[@id=\"bug-popup\"]");
	wait.until(ExpectedConditions.presenceOfElementLocated(errorlog));
	
	WebElement CrashLog=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[2]/label[5]/input"));
	JavascriptExecutor js1=(JavascriptExecutor)driver;
	js1.executeScript("arguments[0].click()",CrashLog);
	WebElement CrashLog1=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[3]/label[1]/input"));
	JavascriptExecutor js=(JavascriptExecutor)driver;
	js.executeScript("arguments[0].click()",CrashLog1);
	screenshotcall("FindbugsPage_Bug10","2.LogofBug10");
	driver.findElement(By.xpath("//*[@id=\"submit-popup\"]")).click();
	System.out.println("The crash bug has been identified and logged accordingly");
	wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//*[@id=\"result-popup\"]"))));
	driver.findElement(By.xpath("//*[@id=\"view-report\"]")).click();
	Thread.sleep(2000);
	screenshotcall("FindbugsPage_Bug10","3.Bug10Report");
	System.out.println("Demo of bug10 done and screenshots are taken for confirmation");
	
	
	
}
//Bug11
public void demo11() throws IOException, InterruptedException {
	driver.findElement(Tourtipclose).click();
	driver.findElement(Findbugspage).click();
	driver.findElement(By.xpath("//*[@id=\"ec_product_image_effect_4481370\"]/a")).click();
	//String mainwindow=driver.getWindowHandle();
	driver.findElement(By.xpath("//*[@id=\"manufacturer-bug\"]/a")).click();
	screenshotcall("FindbugsPage_Bug11","1.Findbugs11");
	String S=driver.getTitle();
	if(S.contains("Page not found")) {
		System.out.println("Bug found in the page");
		
		Thread.sleep(3000);
		WebElement CrashLog=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[2]/label[1]/input"));
		JavascriptExecutor js1=(JavascriptExecutor)driver;
		js1.executeScript("arguments[0].click()",CrashLog);
		WebElement CrashLog1=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[3]/label[3]/input"));//*[@id="bug-popup"]/div[3]/label[3]/input
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].click()",CrashLog1);
		screenshotcall("FindbugsPage_Bug11","2.LogofBug11");
		driver.findElement(By.xpath("//*[@id=\"submit-popup\"]")).click();
		System.out.println("The functional bug has been identified and logged accordingly");
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//*[@id=\"result-popup\"]"))));
		driver.findElement(By.xpath("//*[@id=\"view-report\"]")).click();
		Thread.sleep(2000);
		screenshotcall("FindbugsPage_Bug11","3.Bug11Report");
		System.out.println("Demo of bug11 done and screenshots are taken for confirmation");
		
		
	}
		
}
//Bug12
public void demo12() throws IOException, InterruptedException {
	driver.findElement(Tourtipclose).click();
	driver.findElement(Findbugspage).click();
	driver.findElement(By.xpath("//*[@id=\"ec_product_image_effect_4481370\"]/a")).click();
	driver.findElement(By.xpath("//*[@id=\"ec_image_product_widget_anchor-bracelet_1_0\"]/img")).click();
	driver.findElement(By.className("ec_cart_billing_info_update_loader")).click();
	screenshotcall("FindbugsPage_Bug12","1.Findbugs12");
	
	Thread.sleep(3000);
	WebElement CrashLog=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[2]/label[4]/input"));
	JavascriptExecutor js1=(JavascriptExecutor)driver;
	js1.executeScript("arguments[0].click()",CrashLog);
	WebElement CrashLog1=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[3]/label[2]/input"));//*[@id="bug-popup"]/div[3]/label[3]/input
	JavascriptExecutor js=(JavascriptExecutor)driver;
	js.executeScript("arguments[0].click()",CrashLog1);
	screenshotcall("FindbugsPage_Bug12","2.LogofBug12");
	driver.findElement(By.xpath("//*[@id=\"submit-popup\"]")).click();
	System.out.println("The performance bug has been identified and logged accordingly");
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
	wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//*[@id=\"result-popup\"]"))));
	driver.findElement(By.xpath("//*[@id=\"view-report\"]")).click();
	Thread.sleep(2000);
	screenshotcall("FindbugsPage_Bug12","3.Bug12Report");
	System.out.println("Demo of bug12 done and screenshots are taken for confirmation");
	
	
}
//Bug13
public void demo13() throws InterruptedException, IOException {
	
	driver.findElement(Tourtipclose).click();
	driver.findElement(Findbugspage).click();
	driver.findElement(By.xpath("//*[@id=\"ec_product_image_effect_4481370\"]/a")).click();
	WebElement signinbtn = driver.findElement(By.xpath("//*[@id=\"login-from-side-menu\"]/div[5]/button"));
	JavascriptExecutor js=(JavascriptExecutor)driver;
	js.executeScript("arguments[0].scrollIntoView();", signinbtn);
	driver.findElement(By.xpath("//*[@id=\"ec_account_login_widget_email\"]")).sendKeys("tester@yopmail.com");
	driver.findElement(By.xpath("//*[@id=\"ec_account_login_widget_password\"]")).sendKeys("Password@123");
	signinbtn.click();
	File src1=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	String folderpath1="C:\\Users\\vedav\\OneDrive\\Desktop\\Ranjini's Documents\\Selenium Screenshots";
	File dest1=new File(folderpath1+"\\Main Project-AcademyBugs\\FindBugsPage_Bug4_Positive Testcase\\1.FindBugs4.png");
	FileUtils.copyFile(src1,dest1);
	Thread.sleep(2000);
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
	wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//*[@id=\"bug-popup\"]"))));
	File src2=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	String folderpath2="C:\\Users\\vedav\\OneDrive\\Desktop\\Ranjini's Documents\\Selenium Screenshots";
	File dest2=new File(folderpath2+"\\Main Project-AcademyBugs\\FindBugsPage_Bug4_Positive Testcase\\2.FindBugs4message.png");
	FileUtils.copyFile(src2,dest2);
	WebElement CrashLog=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[2]/label[2]/input"));
	JavascriptExecutor js1=(JavascriptExecutor)driver;
	js1.executeScript("arguments[0].click()",CrashLog);
	WebElement CrashLog1=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[3]/label[2]/input"));
	JavascriptExecutor js2=(JavascriptExecutor)driver;
	js2.executeScript("arguments[0].click()",CrashLog1);
	File src3=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	String folderpath3="C:\\Users\\vedav\\OneDrive\\Desktop\\Ranjini's Documents\\Selenium Screenshots";
	File dest3=new File(folderpath3+"\\Main Project-AcademyBugs\\FindBugsPage_Bug4_Positive Testcase\\3.logofbug4.png");
	FileUtils.copyFile(src3,dest3);
	driver.findElement(By.xpath("//*[@id=\"submit-popup\"]")).click();
	System.out.println("The crash bug has been identified and logged accordingly");
	wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//*[@id=\"result-popup\"]"))));
	driver.findElement(By.xpath("//*[@id=\"view-report\"]")).click();
	Thread.sleep(2000);
	

	File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	String folderpath="C:\\Users\\vedav\\OneDrive\\Desktop\\Ranjini's Documents\\Selenium Screenshots";
	File dest=new File(folderpath+"\\Main Project-AcademyBugs\\FindBugsPage_Bug4_Positive Testcase\\4.Bug4Report.png");
	FileUtils.copyFile(src,dest);
	System.out.println("Demo of bug4(Positive Testcase) done and screenshot is taken for confirmation");
	driver.findElement(By.xpath("//*[@id=\"bugreportPopup\"]/div/button")).click();
	/*WebElement signinbtn1 = driver.findElement(By.xpath("//*[@id=\"login-from-side-menu\"]/div[5]/button"));
	JavascriptExecutor js6=(JavascriptExecutor)driver;
	js6.executeScript("arguments[0].scrollIntoView();", signinbtn1);*/
	
	signinbtn.click();
	Thread.sleep(5000);
	driver.findElement(By.xpath("//*[@id=\"bugreportPopup\"]/div/button")).click();
	//Thread.sleep(3000);
	//driver.navigate().back();
	Thread.sleep(5000);
	driver.findElement(By.xpath("//*[@id=\"ec_image_product_widget_anchor-bracelet_1_0\"]/img")).click();
	//driver.findElement(By.xpath("//*[@id=\"ec_product_image_effect_4481370\"]/a")).click();//*[@id="ec_product_image_effect_4481370"]/a
	driver.findElement(By.xpath("//*[@id=\"secondary\"]/a[2]")).click();
	
	//*[@id="secondary"]/a[2]
	
	Thread.sleep(3000);
	 driver.findElement(By.xpath("//*[@id=\"ec_account_orders\"]/div[2]/div[2]/span")).click();
    screenshotcall("FindbugsPage_Bug13","1.Findbugs13");
    
    
 
	
	Thread.sleep(3000);
	WebElement Log=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[2]/label[4]/input"));
	JavascriptExecutor js3=(JavascriptExecutor)driver;
	js3.executeScript("arguments[0].click()",Log);
	WebElement Log1=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[3]/label[1]/input"));//*[@id="bug-popup"]/div[3]/label[3]/input
	JavascriptExecutor js4=(JavascriptExecutor)driver;
	js4.executeScript("arguments[0].click()",Log1);
	screenshotcall("FindbugsPage_Bug13","2.LogofBug13");
	driver.findElement(By.xpath("//*[@id=\"submit-popup\"]")).click();
	System.out.println("The performance bug has been identified and logged accordingly");
	WebDriverWait wait1=new WebDriverWait(driver,Duration.ofSeconds(30));
	wait1.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//*[@id=\"result-popup\"]"))));
	driver.findElement(By.xpath("//*[@id=\"view-report\"]")).click();
	Thread.sleep(2000);
	screenshotcall("FindbugsPage_Bug13","3.Bug13Report");
	System.out.println("Demo of bug13 done and screenshots are taken for confirmation");
}
//Bug14
public void demo14() throws InterruptedException, IOException {
	driver.findElement(Tourtipclose).click();
	driver.findElement(Findbugspage).click();
	driver.findElement(By.xpath("//*[@id=\"ec_product_image_effect_4481370\"]/a")).click();
	WebElement signinbtn = driver.findElement(By.xpath("//*[@id=\"login-from-side-menu\"]/div[5]/button"));
	JavascriptExecutor js=(JavascriptExecutor)driver;
	js.executeScript("arguments[0].scrollIntoView();", signinbtn);
	driver.findElement(By.xpath("//*[@id=\"ec_account_login_widget_email\"]")).sendKeys("tester@newmail.com");
	driver.findElement(By.xpath("//*[@id=\"ec_account_login_widget_password\"]")).sendKeys("Password@123");
	signinbtn.click();
	File src1=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	String folderpath1="C:\\Users\\vedav\\OneDrive\\Desktop\\Ranjini's Documents\\Selenium Screenshots";
	File dest1=new File(folderpath1+"\\Main Project-AcademyBugs\\FindBugsPage_Bug4_Positive Testcase\\1.FindBugs4.png");
	FileUtils.copyFile(src1,dest1);
	Thread.sleep(2000);
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
	wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//*[@id=\"bug-popup\"]"))));
	File src2=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	String folderpath2="C:\\Users\\vedav\\OneDrive\\Desktop\\Ranjini's Documents\\Selenium Screenshots";
	File dest2=new File(folderpath2+"\\Main Project-AcademyBugs\\FindBugsPage_Bug4_Positive Testcase\\2.FindBugs4message.png");
	FileUtils.copyFile(src2,dest2);
	WebElement CrashLog=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[2]/label[2]/input"));
	JavascriptExecutor js1=(JavascriptExecutor)driver;
	js1.executeScript("arguments[0].click()",CrashLog);
	WebElement CrashLog1=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[3]/label[2]/input"));
	JavascriptExecutor js2=(JavascriptExecutor)driver;
	js2.executeScript("arguments[0].click()",CrashLog1);
	File src3=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	String folderpath3="C:\\Users\\vedav\\OneDrive\\Desktop\\Ranjini's Documents\\Selenium Screenshots";
	File dest3=new File(folderpath3+"\\Main Project-AcademyBugs\\FindBugsPage_Bug4_Positive Testcase\\3.logofbug4.png");
	FileUtils.copyFile(src3,dest3);
	driver.findElement(By.xpath("//*[@id=\"submit-popup\"]")).click();
	System.out.println("The crash bug has been identified and logged accordingly");
	wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//*[@id=\"result-popup\"]"))));
	driver.findElement(By.xpath("//*[@id=\"view-report\"]")).click();
	Thread.sleep(2000);
	

	File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	String folderpath="C:\\Users\\vedav\\OneDrive\\Desktop\\Ranjini's Documents\\Selenium Screenshots";
	File dest=new File(folderpath+"\\Main Project-AcademyBugs\\FindBugsPage_Bug4_Positive Testcase\\4.Bug4Report.png");
	FileUtils.copyFile(src,dest);
	System.out.println("Demo of bug4(Positive Testcase) done and screenshot is taken for confirmation");
	driver.findElement(By.xpath("//*[@id=\"bugreportPopup\"]/div/button")).click();
	signinbtn.click();
	Thread.sleep(5000);
	driver.findElement(By.xpath("//*[@id=\"bugreportPopup\"]/div/button")).click();
	wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"post-1375\"]/div/section/div[2]/div[2]")));
	driver.findElement(By.xpath("//*[@id=\"post-1375\"]/div/section/div[2]/div[2]")).click();
	 screenshotcall("FindbugsPage_Bug14","1.Findbugs14");
	    
	    
	 
		
		Thread.sleep(3000);
		WebElement Log=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[2]/label[3]/input"));
		JavascriptExecutor js3=(JavascriptExecutor)driver;
		js3.executeScript("arguments[0].click()",Log);
		WebElement Log1=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[3]/label[2]/input"));//*[@id="bug-popup"]/div[3]/label[3]/input
		JavascriptExecutor js4=(JavascriptExecutor)driver;
		js4.executeScript("arguments[0].click()",Log1);
		screenshotcall("FindbugsPage_Bug14","2.LogofBug14");
		driver.findElement(By.xpath("//*[@id=\"submit-popup\"]")).click();
		System.out.println("The performance bug has been identified and logged accordingly");
		WebDriverWait wait1=new WebDriverWait(driver,Duration.ofSeconds(30));
		wait1.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//*[@id=\"result-popup\"]"))));
		driver.findElement(By.xpath("//*[@id=\"view-report\"]")).click();
		Thread.sleep(2000);
		screenshotcall("FindbugsPage_Bug14","3.Bug14Report");
		System.out.println("Demo of bug14 done and screenshots are taken for confirmation");
	
	
	
}
//Bug15
public void demo15() throws IOException, InterruptedException {
	// TODO Auto-generated method stub
	
	driver.findElement(Tourtipclose).click();
	driver.findElement(Findbugspage).click();
	driver.findElement(By.xpath("//*[@id=\"ec_product_image_effect_4481370\"]/a")).click();
	driver.findElement(By.xpath("//*[@id=\"secondary\"]/div[6]/div[1]/a")).click();
	screenshotcall("FindbugsPage_Bug15","1.Findbugs15");
	Thread.sleep(3000);
	
	WebElement Log=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[2]/label[1]/input"));
	JavascriptExecutor js3=(JavascriptExecutor)driver;
	js3.executeScript("arguments[0].click()",Log);
	WebElement Log1=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[3]/label[3]/input"));//*[@id="bug-popup"]/div[3]/label[3]/input
	JavascriptExecutor js4=(JavascriptExecutor)driver;
	js4.executeScript("arguments[0].click()",Log1);
	screenshotcall("FindbugsPage_Bug15","2.LogofBug15");
	driver.findElement(By.xpath("//*[@id=\"submit-popup\"]")).click();
	System.out.println("The functional bug has been identified and logged accordingly");
	WebDriverWait wait1=new WebDriverWait(driver,Duration.ofSeconds(30));
	wait1.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//*[@id=\"result-popup\"]"))));
	driver.findElement(By.xpath("//*[@id=\"view-report\"]")).click();
	Thread.sleep(2000);
	screenshotcall("FindbugsPage_Bug15","3.Bug15Report");
	System.out.println("Demo of bug15 done and screenshots are taken for confirmation");
	
	
}
//Bug16
public void demo16() throws IOException, InterruptedException {
	// TODO Auto-generated method stub
	driver.findElement(Tourtipclose).click();
	driver.findElement(Findbugspage).click();
	driver.findElement(By.xpath("//*[@id=\"ec_product_image_effect_4481370\"]/a")).click();
	driver.findElement(By.xpath("//*[@id=\"post-1675\"]/div/section/div[1]/div[3]/form/div[4]")).click();
	screenshotcall("FindbugsPage_Bug16","1.Findbugs16");
	
Thread.sleep(3000);
	
	WebElement Log=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[2]/label[3]/input"));
	JavascriptExecutor js3=(JavascriptExecutor)driver;
	js3.executeScript("arguments[0].click()",Log);
	WebElement Log1=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[3]/label[1]/input"));//*[@id="bug-popup"]/div[3]/label[3]/input
	JavascriptExecutor js4=(JavascriptExecutor)driver;
	js4.executeScript("arguments[0].click()",Log1);
	screenshotcall("FindbugsPage_Bug16","2.LogofBug16");
	driver.findElement(By.xpath("//*[@id=\"submit-popup\"]")).click();
	System.out.println("The content bug has been identified and logged accordingly");
	WebDriverWait wait1=new WebDriverWait(driver,Duration.ofSeconds(30));
	wait1.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//*[@id=\"result-popup\"]"))));
	driver.findElement(By.xpath("//*[@id=\"view-report\"]")).click();
	Thread.sleep(2000);
	screenshotcall("FindbugsPage_Bug16","3.Bug16Report");
	System.out.println("Demo of bug16 done and screenshots are taken for confirmation");
	
	
}
//Bug17
public void demo17() throws InterruptedException, IOException {
	// TODO Auto-generated method stub
	driver.findElement(Tourtipclose).click();
	driver.findElement(Findbugspage).click();
	driver.findElement(By.xpath("//*[@id=\"ec_add_to_cart_5\"]")).click();
	Thread.sleep(3000);
	driver.findElement(By.xpath("//*[@id=\"ec_product_page\"]/div[2]/a")).click();
	
	WebElement shoppingcart = driver.findElement(By.xpath("//*[@id=\"secondary\"]/div[7]"));
	JavascriptExecutor js=(JavascriptExecutor)driver;
	js.executeScript("arguments[0].scrollIntoView();", shoppingcart);
	Actions actions=new Actions(driver);
	actions.moveToElement(shoppingcart).build().perform();
	screenshotcall("FindbugsPage_Bug17","1.Findbugs17");
	System.out.println("Demo of bug17 done and screenshots are taken for confirmation");
	
	
	/*//driver.findElement(By.xpath("//*[@id=\"secondary\"]/div[7]/a/div")).click();
	Thread.sleep(5000);
	WebElement errorsign=driver.findElement(By.xpath("//*[@id=\"ec_cart_widget_row_2111889\"]/a"));
	Actions actions1=new Actions(driver);
	actions1.moveToElement(errorsign).click();
	//driver.findElement(By.xpath("//*[@id=\"ec_cartitem_items_2111889\"]")).click();
	
	screenshotcall("FindbugsPage_Bug17","1.Findbugs17");
	
	Thread.sleep(3000);
		
		WebElement Log=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[2]/label[3]/input"));
		JavascriptExecutor js3=(JavascriptExecutor)driver;
		js3.executeScript("arguments[0].click()",Log);
		WebElement Log1=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[3]/label[3]/input"));//*[@id="bug-popup"]/div[3]/label[3]/input
		JavascriptExecutor js4=(JavascriptExecutor)driver;
		js4.executeScript("arguments[0].click()",Log1);
		screenshotcall("FindbugsPage_Bug17","2.LogofBug17");
		driver.findElement(By.xpath("//*[@id=\"submit-popup\"]")).click();
		System.out.println("The content bug has been identified and logged accordingly");
		WebDriverWait wait1=new WebDriverWait(driver,Duration.ofSeconds(30));
		wait1.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//*[@id=\"result-popup\"]"))));
		driver.findElement(By.xpath("//*[@id=\"view-report\"]")).click();
		Thread.sleep(2000);
		screenshotcall("FindbugsPage_Bug17","3.Bug17Report");
		
	*/
	
}
public void demo18() throws InterruptedException, IOException {
	// TODO Auto-generated method stub
	driver.findElement(Tourtipclose).click();
	driver.findElement(Findbugspage).click();
	driver.findElement(By.xpath("//*[@id=\"ec_add_to_cart_5\"]")).click();
	Thread.sleep(3000);
	driver.findElement(By.xpath("//*[@id=\"ec_product_page\"]/div[2]/a")).click();
	Thread.sleep(2000);
	driver.findElement(By.xpath("//*[@id=\"ec_cart_total\"]")).click();
	
	
	
	screenshotcall("FindbugsPage_Bug18","1.Findbugs18");
	Thread.sleep(3000);
	
	WebElement Log=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[2]/label[1]/input"));
	JavascriptExecutor js3=(JavascriptExecutor)driver;
	js3.executeScript("arguments[0].click()",Log);
	WebElement Log1=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[3]/label[2]/input"));//*[@id="bug-popup"]/div[3]/label[3]/input
	JavascriptExecutor js4=(JavascriptExecutor)driver;
	js4.executeScript("arguments[0].click()",Log1);
	screenshotcall("FindbugsPage_Bug18","2.LogofBug18");
	driver.findElement(By.xpath("//*[@id=\"submit-popup\"]")).click();
	System.out.println("The content bug has been identified and logged accordingly");
	WebDriverWait wait1=new WebDriverWait(driver,Duration.ofSeconds(30));
	wait1.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//*[@id=\"result-popup\"]"))));
	driver.findElement(By.xpath("//*[@id=\"view-report\"]")).click();
	Thread.sleep(2000);
	screenshotcall("FindbugsPage_Bug18","3.Bug18Report");
	System.out.println("Demo of bug18 done and screenshots are taken for confirmation");
	
	
	
}
//Bug19
public void demo19() throws InterruptedException, IOException {
	// TODO Auto-generated method stub
	driver.findElement(Tourtipclose).click();
	driver.findElement(Findbugspage).click();
	driver.findElement(By.xpath("//*[@id=\"ec_product_image_effect_4481370\"]/a")).click();
	driver.findElement(By.xpath("//*[@id=\"secondary\"]/h4[7]/a")).click();
	Thread.sleep(2000);
	driver.findElement(By.xpath("//*[@id=\"ec_account_login_email\"]")).sendKeys("tester@testemail.com");
	driver.findElement(By.xpath("//*[@id=\"ec_account_register\"]/div[2]/form/div[5]/a")).click();
	Thread.sleep(3000);
	driver.findElement(By.xpath("//*[@id=\"ec_account_forgot_password_email\"]")).sendKeys("tester@testemail.com");
	driver.findElement(By.xpath("//*[@id=\"ec_account_forgot_password\"]/div[1]/form/div[3]/input")).click();
	
	screenshotcall("FindbugsPage_Bug19","1.Findbugs19");
	Thread.sleep(5000);
	Thread.sleep(5000);
	//WebDriverWait wait1=new WebDriverWait(driver,Duration.ofSeconds(30));
	//wait1.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//*[@id=\"result-popup\"]"))));
	screenshotcall("FindbugsPage_Bug19","2.Bug19Report");
	System.out.println("Demo of bug19 done and screenshots are taken for confirmation");
	
}
//Bug20
public void demo20() throws InterruptedException, IOException {
	// TODO Auto-generated method stub
	driver.findElement(Tourtipclose).click();
	driver.findElement(Findbugspage).click();
	driver.findElement(By.xpath("//*[@id=\"ec_product_image_effect_4481370\"]/a")).click();
	WebElement signinbtn = driver.findElement(By.xpath("//*[@id=\"login-from-side-menu\"]/div[5]/button"));
	JavascriptExecutor js=(JavascriptExecutor)driver;
	js.executeScript("arguments[0].scrollIntoView();", signinbtn);
	//driver.findElement(By.xpath("//*[@id=\"ec_account_login_widget_email\"]")).sendKeys("tester@newmail.com");
	//driver.findElement(By.xpath("//*[@id=\"ec_account_login_widget_password\"]")).sendKeys("Password@123");
	signinbtn.click();
	
	Thread.sleep(2000);
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
	wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//*[@id=\"bug-popup\"]"))));
	
	WebElement CrashLog=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[2]/label[2]/input"));
	JavascriptExecutor js1=(JavascriptExecutor)driver;
	js1.executeScript("arguments[0].click()",CrashLog);
	WebElement CrashLog1=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[3]/label[2]/input"));
	JavascriptExecutor js2=(JavascriptExecutor)driver;
	js2.executeScript("arguments[0].click()",CrashLog1);
	
	driver.findElement(By.xpath("//*[@id=\"submit-popup\"]")).click();
	//System.out.println("The crash bug has been identified and logged accordingly");
	wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//*[@id=\"result-popup\"]"))));
	driver.findElement(By.xpath("//*[@id=\"view-report\"]")).click();
	Thread.sleep(2000);
	

	driver.findElement(By.xpath("//*[@id=\"bugreportPopup\"]/div/button")).click();
	signinbtn.click();
	Thread.sleep(5000);
	driver.findElement(By.xpath("//*[@id=\"bugreportPopup\"]/div/button")).click();
	
	wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"post-1375\"]/div/section/div[1]/form/div[5]/label")));
	driver.findElement(By.xpath("//*[@id=\"post-1375\"]/div/section/div[1]/form/div[5]/label")).click();
	 screenshotcall("FindbugsPage_Bug20","1.Findbugs20");
	    
	    
	 
		
		Thread.sleep(3000);
		WebElement Log=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[2]/label[2]/input"));
		JavascriptExecutor js3=(JavascriptExecutor)driver;
		js3.executeScript("arguments[0].click()",Log);
		WebElement Log1=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[3]/label[3]/input"));//*[@id="bug-popup"]/div[3]/label[3]/input
		JavascriptExecutor js4=(JavascriptExecutor)driver;
		js4.executeScript("arguments[0].click()",Log1);
		screenshotcall("FindbugsPage_Bug20","2.LogofBug20");
		driver.findElement(By.xpath("//*[@id=\"submit-popup\"]")).click();
		System.out.println("The visual bug has been identified and logged accordingly");
		WebDriverWait wait1=new WebDriverWait(driver,Duration.ofSeconds(30));
		wait1.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//*[@id=\"result-popup\"]"))));
		driver.findElement(By.xpath("//*[@id=\"view-report\"]")).click();
		Thread.sleep(2000);
		screenshotcall("FindbugsPage_Bug20","3.Bug20Report");
		System.out.println("Demo of bug20 done and screenshots are taken for confirmation");
	
	
}
//Bug21
public void demo21() throws IOException, InterruptedException {
	// TODO Auto-generated method stub
	driver.findElement(Tourtipclose).click();
	driver.findElement(Findbugspage).click();
	driver.findElement(By.xpath("//*[@id=\"ec_product_image_effect_4481370\"]/a")).click();
	WebElement allelements = driver.findElement(By.xpath("//*[@id=\"menu3\"]"));//*[@id=\"menu3\"]
	JavascriptExecutor js=(JavascriptExecutor)driver;
	js.executeScript("arguments[0].scrollIntoView();", allelements);
	allelements.click();
	//driver.findElement(By.xpath("//*[@id=\"menu3\"]")).click();
	driver.findElement(By.xpath("//*[@id=\"ec_product_image_effect_4481370\"]/a")).click();
	screenshotcall("FindbugsPage_Bug21","1.Findbugs21");
	
	Thread.sleep(3000);
	WebElement Log=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[2]/label[2]/input"));
	JavascriptExecutor js3=(JavascriptExecutor)driver;
	js3.executeScript("arguments[0].click()",Log);
	WebElement Log1=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[3]/label[3]/input"));//*[@id="bug-popup"]/div[3]/label[3]/input
	JavascriptExecutor js4=(JavascriptExecutor)driver;
	js4.executeScript("arguments[0].click()",Log1);
	screenshotcall("FindbugsPage_Bug21","2.LogofBug21");
	driver.findElement(By.xpath("//*[@id=\"submit-popup\"]")).click();
	System.out.println("The visual bug has been identified and logged accordingly");
	WebDriverWait wait1=new WebDriverWait(driver,Duration.ofSeconds(30));
	wait1.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//*[@id=\"result-popup\"]"))));
	driver.findElement(By.xpath("//*[@id=\"view-report\"]")).click();
	Thread.sleep(2000);
	screenshotcall("FindbugsPage_Bug21","3.Bug21Report");
	System.out.println("Demo of bug21 done and screenshots are taken for confirmation");
	
}
//Bug22
public void demo22() throws IOException, InterruptedException {
	// TODO Auto-generated method stub
	driver.findElement(Tourtipclose).click();
	driver.findElement(Findbugspage).click();
	
	driver.findElement(By.xpath("//*[@id=\"ec_product_image_effect_3981370\"]/a")).click();
	driver.findElement(By.xpath("//*[@id=\"post-6190\"]/div/section/div[1]/div[3]/form/div[6]/div[2]/ul/li[2]/img")).click();
	driver.findElement(By.xpath("//*[@id=\"post-6190\"]/div/section/div[1]/div[3]/form/div[6]/div[2]/div[1]/span")).click();
	screenshotcall("FindbugsPage_Bug22","1.Findbugs22");
	
	
	Thread.sleep(3000);
	WebElement Log=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[2]/label[3]/input"));
	JavascriptExecutor js3=(JavascriptExecutor)driver;
	js3.executeScript("arguments[0].click()",Log);
	WebElement Log1=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[3]/label[3]/input"));//*[@id="bug-popup"]/div[3]/label[3]/input
	JavascriptExecutor js4=(JavascriptExecutor)driver;
	js4.executeScript("arguments[0].click()",Log1);
	screenshotcall("FindbugsPage_Bug22","2.LogofBug22");
	driver.findElement(By.xpath("//*[@id=\"submit-popup\"]")).click();
	System.out.println("The visual bug has been identified and logged accordingly");
	WebDriverWait wait1=new WebDriverWait(driver,Duration.ofSeconds(30));
	wait1.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//*[@id=\"result-popup\"]"))));
	driver.findElement(By.xpath("//*[@id=\"view-report\"]")).click();
	Thread.sleep(2000);
	screenshotcall("FindbugsPage_Bug22","3.Bug22Report");
	System.out.println("Demo of bug22 done and screenshots are taken for confirmation");
}
//Bug23

// TODO Auto-generated method stub
public void demo23() throws IOException, InterruptedException {
	
driver.findElement(Tourtipclose).click();
driver.findElement(Findbugspage).click();
driver.findElement(By.xpath("//*[@id=\"ec_product_image_effect_4481370\"]/a")).click();
driver.findElement((By.xpath("//*[@id=\"post-1675\"]/div/section/div[1]/div[3]/form/div[9]/div[2]/input"))).click();
Thread.sleep(5000);
driver.findElement(By.className("ec_quantity")).clear();
driver.findElement(By.className("ec_quantity")).sendKeys("10");
//driver.findElement(By.xpath("//*[@id=\"ec_cartitem_row_2116839\"]/td[5]/table/tbody/tr[1]/td[3]/input")).click();

//driver.findElement(By.xpath("//*[@id=\"ec_cartitem_row_2116839\"]/td[5]/table/tbody/tr[1]/td[3]/input")).click();


driver.findElement(By.className("ec_cartitem_update_button")).click();
Thread.sleep(5000);

screenshotcall("FindbugsPage_Bug23","1.Findbugs23");


Thread.sleep(3000);
WebElement Log=driver.findElement(By.xpath("//*//*[@id=\"bug-popup\"]/div[2]/label[1]/input"));//*[@id="bug-popup"]/div[2]/label[1]/input
JavascriptExecutor js3=(JavascriptExecutor)driver;
js3.executeScript("arguments[0].click()",Log);
WebElement Log1=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[3]/label[1]/input"));//*[@id="bug-popup"]/div[3]/label[3]/input
JavascriptExecutor js4=(JavascriptExecutor)driver;
js4.executeScript("arguments[0].click()",Log1);
screenshotcall("FindbugsPage_Bug23","2.LogofBug23");
driver.findElement(By.xpath("//*[@id=\"submit-popup\"]")).click();
System.out.println("The functional bug has been identified and logged accordingly");
WebDriverWait wait1=new WebDriverWait(driver,Duration.ofSeconds(30));
wait1.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//*[@id=\"result-popup\"]"))));
driver.findElement(By.xpath("//*[@id=\"view-report\"]")).click();
Thread.sleep(2000);
screenshotcall("FindbugsPage_Bug23","3.Bug23Report");
System.out.println("Demo of bug23 done and screenshots are taken for confirmation");


}


//signin
public void signindemo(String email,String password) throws InterruptedException, IOException {
	// TODO Auto-generated method stub
	driver.findElement(Tourtipclose).click();
	driver.findElement(Findbugspage).click();
	driver.findElement(By.xpath("//*[@id=\"ec_product_image_effect_4481370\"]/a")).click();
	WebElement signinbtn = driver.findElement(By.xpath("//*[@id=\"login-from-side-menu\"]/div[5]/button"));
	JavascriptExecutor js=(JavascriptExecutor)driver;
	js.executeScript("arguments[0].scrollIntoView();", signinbtn);
	driver.findElement(By.xpath("//*[@id=\"ec_account_login_widget_email\"]")).sendKeys(email);
	driver.findElement(By.xpath("//*[@id=\"ec_account_login_widget_password\"]")).sendKeys(password);
	signinbtn.click();
	
	Thread.sleep(2000);
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
	wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//*[@id=\"bug-popup\"]"))));
	
	WebElement CrashLog=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[2]/label[2]/input"));
	JavascriptExecutor js1=(JavascriptExecutor)driver;
	js1.executeScript("arguments[0].click()",CrashLog);
	WebElement CrashLog1=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[3]/label[2]/input"));
	JavascriptExecutor js2=(JavascriptExecutor)driver;
	js2.executeScript("arguments[0].click()",CrashLog1);
	
	driver.findElement(By.xpath("//*[@id=\"submit-popup\"]")).click();
	//System.out.println("The crash bug has been identified and logged accordingly");
	wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//*[@id=\"result-popup\"]"))));
	driver.findElement(By.xpath("//*[@id=\"view-report\"]")).click();
	Thread.sleep(2000);
	

	driver.findElement(By.xpath("//*[@id=\"bugreportPopup\"]/div/button")).click();
	signinbtn.click();
	Thread.sleep(5000);
	driver.findElement(By.xpath("//*[@id=\"bugreportPopup\"]/div/button")).click();
	Thread.sleep(5000);
	Thread.sleep(5000);
	String Currenturl=driver.getCurrentUrl();
	String Testurl="https://academybugs.com/account/?ec_page=login&account_error=login_failed";
	if(!Currenturl.equalsIgnoreCase(Testurl))
	{
		
	
	System.out.println("The existing user is signed in and ready for shopping");
	screenshotcall("FindBugsPage_Signin","PositiveTestCaseSignindemo");
	}
	else
	{
		System.out.println("User needs to signup.No record of the user found");
		screenshotcall("FindBugsPage_Signin","NegativeTestCaseSignindemo");
	}
	
}
//signup
public void signupdemo(String firstname, String lastname, String email, String email2, String password,
		String password2) throws InterruptedException, IOException {
	// TODO Auto-generated method stub
	driver.findElement(Tourtipclose).click();
	driver.findElement(Findbugspage).click();
	driver.findElement(By.xpath("//*[@id=\"ec_product_image_effect_4481370\"]/a")).click();
	driver.findElement(By.xpath("//*[@id=\"secondary\"]/h4[7]/a")).click();
	Thread.sleep(3000);
	driver.findElement(By.xpath("//*[@id=\"ec_account_register_first_name\"]")).sendKeys(firstname);
	driver.findElement(By.xpath("//*[@id=\"ec_account_register_last_name\"]")).sendKeys(lastname);
	driver.findElement(By.xpath("//*[@id=\"ec_account_register_email\"]")).sendKeys(email);
	driver.findElement(By.xpath("//*[@id=\"ec_account_register_retype_email\"]")).sendKeys(email2);
	driver.findElement(By.xpath("//*[@id=\"ec_account_register_password\"]")).sendKeys(password);
	driver.findElement(By.xpath("//*[@id=\"ec_account_register_password_retype\"]")).sendKeys(password2);
	driver.findElement(By.xpath("//*[@id=\"ec_account_register\"]/div[1]/form/div[8]/input[2]")).click();
	Thread.sleep(3000);
	String testurl="https://academybugs.com/account/?ec_page=dashboard";
	String currenturl=driver.getCurrentUrl();
	if(currenturl.equals(testurl))
	{
		System.out.println("User signup successfull");
		screenshotcall("FindBugsPage_Signup","PositiveTestCaseSighnupdemo");
		
		newuserdetails(firstname,lastname);
		
		//purchasecheckout();
	}
	else
	{
		System.out.println("User signup not successfull. Check existing user or errors in signup");
		screenshotcall("FindBugsPage_Signup","NegativeTestCaseSighnupdemo");
		driver.findElement(By.xpath("//*[@id=\"ec_account_login_email\"]")).sendKeys(email);
		driver.findElement(By.xpath("//*[@id=\"ec_account_login_password\"]")).sendKeys(password);
		driver.findElement(By.xpath("//*[@id=\"ec_account_register\"]/div[2]/form/div[5]/input")).click();
		Thread.sleep(5000);
		String url="https://academybugs.com/account/?ec_page=dashboard&account_success=login_success";
		String curl=driver.getCurrentUrl();
		if(curl.equals(url))
		{
			System.out.println("Returning customer is logged in and can do the purchases");
		}else
			System.out.println("Error in signup and can't move forward with  purchase");
	}
	
}
//cartflow(positive)
public void cartflow() throws InterruptedException, IOException {
	// TODO Auto-generated method stub
	
	driver.findElement(Tourtipclose).click();
	driver.findElement(Findbugspage).click();
	driver.findElement(By.xpath("//*[@id=\"ec_product_image_effect_4481370\"]/a")).click();
	driver.findElement(By.xpath("//*[@id=\"secondary\"]/h4[7]/a")).click();
	Thread.sleep(5000);
	driver.findElement(By.xpath("//*[@id=\"ec_account_login_email\"]")).sendKeys("tester@yopmail.com");
	driver.findElement(By.xpath("//*[@id=\"ec_account_login_password\"]")).sendKeys("Password@123");
	driver.findElement(By.xpath("//*[@id=\"ec_account_register\"]/div[2]/form/div[5]/input")).click();
	Thread.sleep(3000);
	driver.findElement(By.xpath("//*[@id=\"menu-item-561\"]/a")).click();
	driver.findElement(By.xpath("//*[@id=\"ec_product_image_effect_4481370\"]/a")).click();
	driver.findElement(By.xpath("//*[@id=\"post-1675\"]/div/section/div[1]/div[3]/form/div[9]/div[2]/input")).click();
	Thread.sleep(3000);
	driver.findElement(By.xpath("//*[@id=\"ec_cart_totals\"]/div[6]/a")).click();
	Thread.sleep(3000);
	driver.findElement(By.xpath("//*[@id=\"wpeasycart_checkout_details_form\"]/div[1]/div[15]/input")).click();
	Thread.sleep(3000);
	driver.findElement(By.xpath("//*[@id=\"wpeasycart_payment_shipping_method_form\"]/div[2]/div[19]/input")).click();
	Thread.sleep(3000);
	screenshotcall("Cartflow","Positive_Summaryofpurchse");
	
	driver.findElement(By.xpath("//*[@id=\"ec_cart_submit_order\"]")).click();
	screenshotcall("Cartflow","DemoTestSiteWarning");
	System.out.println("Generic cart flow from adding to cart to purchase is verified.(Positive WorkFlow)");
}
public void negativecartflow() throws InterruptedException, IOException
{
	//driver.findElement(Tourtipclose).click();
	driver.findElement(Findbugspage).click();
	driver.findElement(By.xpath("//*[@id=\"ec_product_image_effect_4481370\"]/a")).click();
	driver.findElement(By.xpath("//*[@id=\"secondary\"]/h4[7]/a")).click();
	Thread.sleep(5000);
	driver.findElement(By.xpath("//*[@id=\"ec_account_register_first_name\"]")).sendKeys("Newuser5");
	driver.findElement(By.xpath("//*[@id=\"ec_account_register_last_name\"]")).sendKeys("Tester");
	driver.findElement(By.xpath("//*[@id=\"ec_account_register_email\"]")).sendKeys("newuser5email@gmail.com");
	driver.findElement(By.xpath("//*[@id=\"ec_account_register_retype_email\"]")).sendKeys("newuser5email@gmail.com");
	driver.findElement(By.xpath("//*[@id=\"ec_account_register_password\"]")).sendKeys("password@123");
	driver.findElement(By.xpath("//*[@id=\"ec_account_register_password_retype\"]")).sendKeys("password@123");
	driver.findElement(By.xpath("//*[@id=\"ec_account_register\"]/div[1]/form/div[8]/input[2]")).click();
	Thread.sleep(3000);
	String curl=driver.getCurrentUrl();
	if(curl.equals("https://academybugs.com/account/?ec_page=dashboard"))
	{
		driver.findElement(By.xpath("//*[@id=\"ec_account_dashboard\"]/div[3]/div[2]/a")).click();
	driver.findElement(By.xpath("//*[@id=\"ec_account_billing_information_first_name\"]")).sendKeys("TesterName");
	driver.findElement(By.xpath("//*[@id=\"ec_account_billing_information_city\"]")).sendKeys("AbuDhabi");
	driver.findElement(By.xpath("//*[@id=\"ec_account_billing_information\"]/div[2]/form/div[12]/input")).click();
	System.out.println("Cart Workflow ended due to missing information");
	System.out.println("Negative cartflow test case executed");
	}
	else
		System.out.println("Cart Workflow ended due to missing information");
		
}
//newuserdetails //positive workflow
public void newuserdetails(String firstname,String lastname) throws InterruptedException, IOException
{
	driver.findElement(By.xpath("//*[@id=\"ec_account_dashboard\"]/div[3]/div[2]/a")).click();
	Thread.sleep(3000);
	WebElement Country=driver.findElement(By.xpath("//*[@id=\"ec_account_billing_information_country\"]"));
	Select country=new Select(Country);
	country.selectByContainsVisibleText("Bahrain");
	driver.findElement(By.xpath("//*[@id=\"ec_account_billing_information_first_name\"]")).sendKeys(firstname);
	driver.findElement(By.xpath("//*[@id=\"ec_account_billing_information_last_name\"]")).sendKeys(lastname);
	driver.findElement(By.xpath("//*[@id=\"ec_account_billing_information_address\"]")).sendKeys("House 235, Rose Villa");
	driver.findElement(By.xpath("//*[@id=\"ec_account_billing_information_city\"]")).sendKeys("Manama");
	driver.findElement(By.xpath("//*[@id=\"ec_account_billing_information_state\"]")).sendKeys("Manama");
	driver.findElement(By.xpath("//*[@id=\"ec_account_billing_information_zip\"]")).sendKeys("444000");
	driver.findElement(By.xpath("//*[@id=\"ec_account_billing_information_phone\"]")).sendKeys("1234567");
	driver.findElement(By.xpath("//*[@id=\"ec_account_billing_information\"]/div[2]/form/div[12]/input")).click();
	driver.findElement(By.xpath("//*[@id=\"ec_account_billing_information\"]/div[2]/form/div[12]/span")).click();
	
	screenshotcall("FindbugsPage_Bug24","1.Findbugs24");


	Thread.sleep(3000);
	WebElement Log=driver.findElement(By.xpath("//*//*[@id=\"bug-popup\"]/div[2]/label[4]/input"));//*[@id="bug-popup"]/div[2]/label[1]/input
	JavascriptExecutor js3=(JavascriptExecutor)driver;
	js3.executeScript("arguments[0].click()",Log);
	WebElement Log1=driver.findElement(By.xpath("//*[@id=\"bug-popup\"]/div[3]/label[1]/input"));//*[@id="bug-popup"]/div[3]/label[3]/input
	JavascriptExecutor js4=(JavascriptExecutor)driver;
	js4.executeScript("arguments[0].click()",Log1);
	screenshotcall("FindbugsPage_Bug24","2.LogofBug24");
	driver.findElement(By.xpath("//*[@id=\"submit-popup\"]")).click();
	System.out.println("The functional bug has been identified and logged accordingly");
	WebDriverWait wait1=new WebDriverWait(driver,Duration.ofSeconds(30));
	wait1.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//*[@id=\"result-popup\"]"))));
	driver.findElement(By.xpath("//*[@id=\"view-report\"]")).click();
	Thread.sleep(2000);
	screenshotcall("FindbugsPage_Bug24","3.Bug24Report");
	System.out.println("Demo of bug24 done and screenshots are taken for confirmation");

	
	
}

public void contentcheck() {
	// TODO Auto-generated method stub
	driver.findElement(Tourtipclose).click();
	driver.findElement(Findbugspage).click();
	List<WebElement> allproducts=driver.findElements(By.className("ec_product_li"));
	int total=allproducts.size();
	System.out.println("Total type of products available in the website for purchase is "+total);
	for(int i=0;i<total;i++)
	{
	WebElement Product=allproducts.get(i);
	
	String Pdt=Product.getText();
	String[] singlepdt=Pdt.split("\n");
	
	System.out.println("Product "+i+" is "+singlepdt[0]);
	
	
}
}
public void callsort() throws InterruptedException {
	// TODO Auto-generated method stub
	
	driver.findElement(Tourtipclose).click();
	driver.findElement(Findbugspage).click();
	List<WebElement> allproducts=driver.findElements(By.className("ec_product_li"));
	int total=allproducts.size();
	System.out.println("Total type of products available in the website for purchase is "+total);
	
	WebElement Product=allproducts.get(0);
	
	String Pdt=Product.getText();
	if(Pdt.equals(driver.findElement(By.xpath("//*[@id=\"ec_product_image_effect_4481370\"]/a")).getText()));
	System.out.println("Default sorting");
	Select sort=new Select(driver.findElement(By.xpath("//*[@id=\"sortfield\"]")));
	sort.selectByIndex(1);
	Thread.sleep(3000);
	WebElement Lowprice=driver.findElement(By.id("ec_product_li_4881370"));
	String LP=Lowprice.getText();
	System.out.println("Lowest price prodcut is "+LP);
	List<WebElement> allproducts1=driver.findElements(By.className("ec_product_li"));
	WebElement LP1=allproducts1.get(0);
	String Price=LP1.getText();
	System.out.println("The first product in the page after sorting is "+Price);
	if(LP.equals(Price))
	System.out.println("Low to High sorting done");
	else
		System.out.println("Some error occured");
	Select sort2=new Select(driver.findElement(By.xpath("//*[@id=\"sortfield\"]")));
	sort2.selectByIndex(2);
	Thread.sleep(3000);
	WebElement Highprice=driver.findElement(By.id("ec_product_li_3281370"));
	String HP=Highprice.getText();
	System.out.println("Highest priced product is "+HP);
	List<WebElement> allproducts2=driver.findElements(By.className("ec_product_li"));
	WebElement HP1=allproducts2.get(0);
	String price2=HP1.getText();
	if(price2.equals(HP))
		System.out.println("High to Low sorting done");
	else
		System.out.println("Some error occured");
	
	
}
}


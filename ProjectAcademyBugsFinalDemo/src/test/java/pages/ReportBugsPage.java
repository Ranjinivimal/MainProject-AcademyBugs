package pages;

import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ReportBugsPage {
	
	private WebDriver driver;
	private By Tourtipclose=By.xpath("//div[@id='TourTip0']//button[@type='button'][normalize-space()='×']");
	private By ReportPage=By.xpath("//*[@id=\"menu-item-5687\"]/a");
	


public ReportBugsPage(WebDriver driver)
{
	this.driver=driver;
}









public void reportdemo() throws IOException, InterruptedException {
	driver.findElement(Tourtipclose).click();
	driver.findElement(ReportPage).click();
	FindBugsPage Screenshot=new FindBugsPage(driver);
	
	
	System.out.println("ReportingPage testing for Bug1");
	
	//demo for bug1
	String mainwindow=driver.getWindowHandle();
	
	driver.findElement(By.xpath("//*[@id=\"academy-large-popup-image\"]")).click();
	
	Set<String> allwindows=driver.getWindowHandles();
	for(String window:allwindows)
		if(!window.equals(mainwindow))
			driver.switchTo().window(window);
	
	driver.findElement(By.xpath("//*[@id=\"ec_product_image_effect_4481370\"]/a")).click();
	driver.findElement(By.xpath("//*[@id=\"post-1675\"]/div/section/div[1]/div[2]/div[1]/img")).click();
	Screenshot.screenshotcall("ReportBugsPage", "2.DemoofBug1");
	driver.findElement(By.xpath("//*[@id=\"ec_details_large_popup_4481370\"]/div/div/div/div[2]/input")).click();
	driver.switchTo().window(mainwindow);
	
	WebElement Issuetitle=driver.findElement(By.xpath("//*[@id=\"issue-title-form-group-1\"]/div/select"));
	Select Issue1=new Select(Issuetitle);
	Issue1.selectByContainsVisibleText("Windows 10 – Product Details Page – Broken image when product image expanded");
	
	WebElement Issuetype=driver.findElement(By.xpath("//*[@id=\"issue-type-form-group-1\"]/div/select"));
	Select Issue2=new Select(Issuetype);
	Issue2.selectByContainsVisibleText("Visual");
	
	
	driver.findElement(By.xpath("//*[@id=\"frequency-form-group-1\"]/div/div/label[1]/div/input")).click();
	driver.findElement(By.xpath("//*[@id=\"priority-form-group-1\"]/div/div/label[1]/div/input")).click();
	
	
	
	WebElement Source1=driver.findElement(By.xpath("//*[@id=\"bug-1-sortable-2\"]/li[1]"));
	WebElement Source2=driver.findElement(By.xpath("//*[@id=\"bug-1-sortable-2\"]/li[3]"));
	WebElement Source3=driver.findElement(By.xpath("//*[@id=\"bug-1-sortable-2\"]/li[4]"));
	
	WebElement Target=driver.findElement(By.xpath("//*[@id=\"bug-1-sortable-1\"]"));
	
	Actions actions = new Actions(driver);
	
	actions.dragAndDrop(Source1, Target).perform();
	actions.dragAndDrop(Source2, Target).perform();
	actions.dragAndDrop(Source3, Target).perform();
	
	
	WebElement ExpectedResult=driver.findElement(By.xpath("//*[@id=\"expected-result-form-group-1\"]/div/select"));
	Select ER=new Select(ExpectedResult);
	ER.selectByContainsVisibleText("An expanded image of the product is shown");
	

	WebElement ActualResult=driver.findElement(By.xpath("//*[@id=\"actual-result-form-group-1\"]/div/select"));
	Select AR=new Select(ActualResult);
	AR.selectByContainsVisibleText("A blank overlay with a broken image icon shows up");
	
	WebElement ErrorMessage=driver.findElement(By.xpath("//*[@id=\"error-message-form-group-1\"]/div/select"));
	Select EM=new Select(ErrorMessage);
	EM.selectByContainsVisibleText("Leave the field blank");
	
	driver.findElement(By.xpath("//*[@id=\"reportBugImage3\"]")).click();
	driver.findElement(By.xpath("//*[@id=\"reportBugVideo3\"]")).click();
	driver.findElement(By.xpath("//*[@id=\"reportBugLog2\"]")).click();
	driver.findElement(By.xpath("//*[@id=\"submit-bug-report-1\"]")).click();
	//Thread.sleep(5000);
	WebDriverWait wait1a=new WebDriverWait(driver,Duration.ofSeconds(30));
	WebElement videoplay1=driver.findElement(By.xpath("//*[@id=\"log-form-group-1\"]/div/div[2]/div/a/img"));
	wait1a.until(ExpectedConditions.invisibilityOf(videoplay1));
	
	
	Screenshot.screenshotcall("ReportBugsPage", "1.Report 1");
	
	System.out.println("Bug1 is reported through Report Page and screenshot is taken for visual confirmation");
	
	
	//Reporting Bug2
	System.out.println("ReportingPage testing for Bug2");
	driver.findElement(By.xpath("//*[@id=\"second-tab\"]")).click();
	Thread.sleep(3000);
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
	
	WebElement Issuetitle2=driver.findElement(By.xpath("//*[@id=\"issue-title-form-group-2\"]/div/select"));
	wait.until(ExpectedConditions.elementToBeClickable(Issuetitle2));
	Select Issue2a=new Select(Issuetitle2);
	Issue2a.selectByContainsVisibleText("Windows 10 – Cart – Infinite loading when trying to remove product from cart");
	
	WebElement Issuetype2=driver.findElement(By.xpath("//*[@id=\"issue-type-form-group-2\"]/div/select"));
	Select Issue2b=new Select(Issuetype2);
	Issue2b.selectByContainsVisibleText("Performance");
	
	
	driver.findElement(By.xpath("//*[@id=\"frequency-form-group-2\"]/div/div/label[1]/div/input")).click();
	driver.findElement(By.xpath("//*[@id=\"priority-form-group-2\"]/div/div/label[3]/div/input")).click();
	
	
	
	WebElement Source1a=driver.findElement(By.xpath("//*[@id=\"bug-2-sortable-2\"]/li[7]"));
	WebElement Source2a=driver.findElement(By.xpath("//*[@id=\"bug-2-sortable-2\"]/li[4]"));
	WebElement Source3a=driver.findElement(By.xpath("//*[@id=\"bug-2-step-5\"]"));
	WebElement Source4a=driver.findElement(By.xpath("//*[@id=\"bug-2-sortable-2\"]/li[3]"));
	
	WebElement Target2=driver.findElement(By.xpath("//*[@id=\"bug-2-sortable-1\"]"));//*[@id="bug-2-sortable-1"]
	
	Actions actions1 = new Actions(driver);
	
	actions1.dragAndDrop(Source1a, Target2).perform();
	actions1.dragAndDrop(Source2a, Target2).perform();
	actions1.dragAndDrop(Source3a, Target2).perform();
	actions1.dragAndDrop(Source4a, Target2).perform();
	
	WebElement ExpectedResult2=driver.findElement(By.xpath("//*[@id=\"expected-result-form-group-2\"]/div/select"));
	Select ER2=new Select(ExpectedResult2);
	ER2.selectByContainsVisibleText("The product should be removed from the cart");
	

	WebElement ActualResult2=driver.findElement(By.xpath("//*[@id=\"actual-result-form-group-2\"]/div/select"));
	Select AR2=new Select(ActualResult2);
	AR2.selectByContainsVisibleText("The removing process doesn't end");
	
	WebElement ErrorMessage2=driver.findElement(By.xpath("//*[@id=\"error-message-form-group-2\"]/div/select"));
	Select EM2=new Select(ErrorMessage2);
	EM2.selectByContainsVisibleText("Leave the field blank");
	
	driver.findElement(By.xpath("//*[@id=\"reportBugImage6\"]")).click();
	driver.findElement(By.xpath("//*[@id=\"reportBugVideo6\"]")).click();
	driver.findElement(By.xpath("//*[@id=\"reportBugLog6\"]")).click();
	driver.findElement(By.xpath("//*[@id=\"submit-bug-report-2\"]/span[2]")).click();
	
	//Thread.sleep(5000);
	WebDriverWait wait2a=new WebDriverWait(driver,Duration.ofSeconds(30));
	WebElement videoplay2=driver.findElement(By.xpath("//*[@id=\"log-form-group-2\"]/div/div[2]/div/a/img"));
	wait2a.until(ExpectedConditions.invisibilityOf(videoplay2));
	
	Screenshot.screenshotcall("ReportBugsPage", "1.Report 2");
	
	System.out.println("Bug2 is reported through Report Page and screenshot is taken for visual confirmation");
	
	//Reporting Bug3
	
	
	
	System.out.println("ReportingPage testing for Bug3");
	driver.findElement(By.xpath("//*[@id=\"third-tab\"]")).click();
	Thread.sleep(3000);
	WebDriverWait wait3=new WebDriverWait(driver,Duration.ofSeconds(30));
	
	WebElement Issuetitle3=driver.findElement(By.xpath("//*[@id=\"issue-title-form-group-3\"]/div/select"));
	wait3.until(ExpectedConditions.elementToBeClickable(Issuetitle3));
	Select Issue3a=new Select(Issuetitle3);
	Issue3a.selectByContainsVisibleText("Windows 10 – Cart – Page freezes when clicking Checkout button");
	
	WebElement Issuetype3=driver.findElement(By.xpath("//*[@id=\"issue-type-form-group-3\"]/div/select"));
	Select Issue3b=new Select(Issuetype3);
	Issue3b.selectByContainsVisibleText("Crash");
	
	
	driver.findElement(By.xpath("//*[@id=\"frequency-form-group-3\"]/div/div/label[1]/div/input")).click();
	driver.findElement(By.xpath("//*[@id=\"priority-form-group-3\"]/div/div/label[3]/div/input")).click();
	
	
	
	WebElement Source1a3=driver.findElement(By.xpath("//*[@id=\"bug-3-step-1\"]"));
	WebElement Source2a3=driver.findElement(By.xpath("//*[@id=\"bug-3-step-3\"]"));
	WebElement Source3a3=driver.findElement(By.xpath("//*[@id=\"bug-3-step-4\"]"));
	WebElement Source4a3=driver.findElement(By.xpath("//*[@id=\"bug-3-sortable-2\"]/li[7]"));
	
	WebElement Target3=driver.findElement(By.xpath("//*[@id=\"bug-3-sortable-1\"]"));//*[@id="bug-2-sortable-1"]
	
	Actions actions3 = new Actions(driver);
	
	actions3.dragAndDrop(Source1a3, Target3).perform();
	
	actions3.dragAndDrop(Source2a3, Target3).perform();
	Thread.sleep(3000);
	
	
	actions3.dragAndDrop(Source3a3, Target3).build().perform();
	Thread.sleep(1000);
	WebElement lastItemAfterDrop3 = driver.findElement(By.xpath("//*[@id=\"bug-3-sortable-1\"]/li[last()]"));
	

	actions3.dragAndDrop(Source4a3, lastItemAfterDrop3).perform();
	 // Give time for the list to update
	
	//actions3.dragAndDrop(Source4a3, Target3).perform();
	
	WebElement ExpectedResult3=driver.findElement(By.xpath("//*[@id=\"expected-result-form-group-3\"]/div/select"));
	Select ER3=new Select(ExpectedResult3);
	ER3.selectByContainsVisibleText("Clicking the button opens the checkout page");
	

	WebElement ActualResult3=driver.findElement(By.xpath("//*[@id=\"actual-result-form-group-3\"]/div/select"));
	Select AR3=new Select(ActualResult3);
	AR3.selectByContainsVisibleText("Clicking the button makes the page unresponsive");
	
	WebElement ErrorMessage3=driver.findElement(By.xpath("//*[@id=\"error-message-form-group-3\"]/div/select"));
	Select EM3=new Select(ErrorMessage3);
	EM3.selectByContainsVisibleText("Leave the field blank");
	
	driver.findElement(By.xpath("//*[@id=\"reportBugImage7\"]")).click();
	driver.findElement(By.xpath("//*[@id=\"reportBugVideo8\"]")).click();
	driver.findElement(By.xpath("//*[@id=\"reportBugLog8\"]")).click();
	driver.findElement(By.xpath("//*[@id=\"submit-bug-report-3\"]")).click();
	
	//Thread.sleep(5000);
	WebDriverWait wait3a=new WebDriverWait(driver,Duration.ofSeconds(30));
	WebElement videoplay=driver.findElement(By.xpath("//*[@id=\"log-form-group-3\"]/div/div[2]/div/a/img"));
	wait3a.until(ExpectedConditions.invisibilityOf(videoplay));
	Screenshot.screenshotcall("ReportBugsPage", "1.Report 3");
	
	System.out.println("Bug3 is reported through Report Page and screenshot is taken for visual confirmation");
	
	//Reporting Bug4
	
	System.out.println("ReportingPage testing for Bug4");
	driver.findElement(By.xpath("//*[@id=\"fourth-tab\"]")).click();
	Thread.sleep(3000);
	
	
	WebDriverWait wait4=new WebDriverWait(driver,Duration.ofSeconds(30));
	
	WebElement Issuetitle4=driver.findElement(By.xpath("//*[@id=\"issue-title-form-group-4\"]/div/select"));
	wait4.until(ExpectedConditions.elementToBeClickable(Issuetitle4));
	Select Issue4a=new Select(Issuetitle4);
	Issue4a.selectByContainsVisibleText("Windows 10 – Create an Account – Register button opens an error page");
	
	WebElement Issuetype4=driver.findElement(By.xpath("//*[@id=\"issue-type-form-group-4\"]/div/select"));
	Select Issue4b=new Select(Issuetype4);
	Issue4b.selectByContainsVisibleText("Functional");
	
	
	driver.findElement(By.xpath("//*[@id=\"frequency-form-group-4\"]/div/div/label[1]/div/input")).click();
	driver.findElement(By.xpath("//*[@id=\"priority-form-group-4\"]/div/div/label[3]/div/input")).click();
	
	
	
	WebElement Source1a4=driver.findElement(By.xpath("//*[@id=\"bug-4-sortable-2\"]/li[9]"));
	WebElement Source2a4=driver.findElement(By.xpath("//*[@id=\"bug-4-step-5\"]"));
	WebElement Source3a4=driver.findElement(By.xpath("//*[@id=\"bug-4-sortable-2\"]/li[3]"));
	
	
	WebElement Source4a4=driver.findElement(By.xpath("//*[@id=\"bug-4-step-7\"]"));
	WebElement Source5a4=driver.findElement(By.xpath("//*[@id=\"bug-4-step-1\"]"));
	WebElement Source6a4=driver.findElement(By.xpath("//*[@id=\"bug-4-sortable-2\"]/li[8]"));
	
	
	
	
	WebElement Target4=driver.findElement(By.xpath("//*[@id=\"bug-4-sortable-1\"]"));//*[@id="bug-2-sortable-1"]
	
	Actions actions4 = new Actions(driver);
	
	actions4.dragAndDrop(Source1a4, Target4).perform();
	actions4.dragAndDrop(Source2a4, Target4).perform();
	actions4.dragAndDrop(Source3a4, Target4).perform();
    WebElement lastItemAfterDrop3a4 = driver.findElement(By.xpath("//*[@id=\"bug-4-sortable-1\"]/li[last()]"));
    Thread.sleep(1000);
	
	actions4.dragAndDrop(Source4a4, lastItemAfterDrop3a4).perform();
	WebElement lastItemAfterDrop4a4 = driver.findElement(By.xpath("//*[@id=\"bug-4-sortable-1\"]/li[last()]"));
    Thread.sleep(1000);
	
	actions4.dragAndDrop(Source5a4, lastItemAfterDrop4a4).perform();
	WebElement lastItemAfterDrop5a4 = driver.findElement(By.xpath("//*[@id=\"bug-4-sortable-1\"]/li[last()]"));
    Thread.sleep(1000);
	
	actions4.dragAndDrop(Source6a4, lastItemAfterDrop5a4).perform();
	
	
	
	WebElement ExpectedResult4=driver.findElement(By.xpath("//*[@id=\"expected-result-form-group-4\"]/div/select"));
	Select ER4=new Select(ExpectedResult4);
	ER4.selectByContainsVisibleText("Clicking the Register button should register the user");
	

	WebElement ActualResult4=driver.findElement(By.xpath("//*[@id=\"actual-result-form-group-4\"]/div/select"));
	Select AR4=new Select(ActualResult4);
	AR4.selectByContainsVisibleText("Clicking the Register button opens an error page");
	
	WebElement ErrorMessage4=driver.findElement(By.xpath("//*[@id=\"error-message-form-group-4\"]/div/select"));
	Select EM4=new Select(ErrorMessage4);
	EM4.selectByContainsVisibleText("We are unable to process your request due to a system error. Please try again later.");
	
	driver.findElement(By.xpath("//*[@id=\"reportBugImage11\"]")).click();
	driver.findElement(By.xpath("//*[@id=\"reportBugVideo12\"]")).click();
	driver.findElement(By.xpath("//*[@id=\"reportBugLog12\"]")).click();
	driver.findElement(By.xpath("//*[@id=\"submit-bug-report-4\"]")).click();
	
	//Thread.sleep(5000);
	Thread.sleep(3000);
	WebDriverWait wait4a=new WebDriverWait(driver,Duration.ofSeconds(30));
	WebElement videoplay4=driver.findElement(By.xpath("//*[@id=\"log-form-group-4\"]/div/div[2]/div/a/img"));
	wait4a.until(ExpectedConditions.invisibilityOf(videoplay4));
	
	
	Screenshot.screenshotcall("ReportBugsPage", "1.Report 4");
	
	System.out.println("Bug4 is reported through Report Page and screenshot is taken for visual confirmation");
	
	//Reporting Bug5
	
	System.out.println("ReportingPage testing for Bug5");
	driver.findElement(By.xpath("//*[@id=\"fifth-tab\"]")).click();
	Thread.sleep(3000);
	
	
	WebDriverWait wait5=new WebDriverWait(driver,Duration.ofSeconds(30));
	
	WebElement Issuetitle5=driver.findElement(By.xpath("//*[@id=\"issue-title-form-group-5\"]/div/select"));
	wait5.until(ExpectedConditions.elementToBeClickable(Issuetitle5));
	Select Issue5a=new Select(Issuetitle5);
	Issue5a.selectByContainsVisibleText("Windows 10 – Blue Tshirt – The checkout button is in Spanish");
	
	WebElement Issuetype5=driver.findElement(By.xpath("//*[@id=\"issue-type-form-group-5\"]/div/select"));
	Select Issue5b=new Select(Issuetype5);
	Issue5b.selectByContainsVisibleText("Content");
	
	
	driver.findElement(By.xpath("//*[@id=\"frequency-form-group-5\"]/div/div/label[1]/div/input")).click();
	driver.findElement(By.xpath("//*[@id=\"priority-form-group-5\"]/div/div/label[2]/div/input")).click();
	
	
	
	WebElement Source1a5=driver.findElement(By.xpath("//*[@id=\"bug-5-sortable-2\"]/li[4]"));
	WebElement Source2a5=driver.findElement(By.xpath("//*[@id=\"bug-5-sortable-2\"]/li[3]"));
	WebElement Source3a5=driver.findElement(By.xpath("//*[@id=\"bug-5-sortable-2\"]/li[5]"));
	
	
	WebElement Source4a5=driver.findElement(By.xpath("//*[@id=\"bug-5-step-7\"]"));
	
	
	
	
	WebElement Target5=driver.findElement(By.xpath("//*[@id=\"bug-5-sortable-1\"]"));//*[@id="bug-2-sortable-1"]
	
	Actions actions5 = new Actions(driver);
	
	actions5.dragAndDrop(Source1a5, Target5).perform();
	actions5.dragAndDrop(Source2a5, Target5).perform();
	actions5.dragAndDrop(Source3a5, Target5).perform();
    WebElement lastItemAfterDrop3a5 = driver.findElement(By.xpath("//*[@id=\"bug-5-sortable-1\"]/li[last()]"));
    Thread.sleep(1000);
	actions5.dragAndDrop(Source4a5, lastItemAfterDrop3a5).perform();
	
	
	WebElement ExpectedResult5=driver.findElement(By.xpath("//*[@id=\"expected-result-form-group-5\"]/div/select"));
	Select ER5=new Select(ExpectedResult5);
	ER5.selectByContainsVisibleText("The Checkout button should be in English");
	

	WebElement ActualResult5=driver.findElement(By.xpath("//*[@id=\"actual-result-form-group-5\"]/div/select"));
	Select AR5=new Select(ActualResult5);
	AR5.selectByContainsVisibleText("The Checkout button is in Spanish, i.e. \"revisa\"");
	
	WebElement ErrorMessage5=driver.findElement(By.xpath("//*[@id=\"error-message-form-group-5\"]/div/select"));
	Select EM5=new Select(ErrorMessage5);
	EM5.selectByContainsVisibleText("Leave the field blank");
	
	driver.findElement(By.xpath("//*[@id=\"reportBugImage15\"]")).click();
	driver.findElement(By.xpath("//*[@id=\"reportBugVideo13\"]")).click();
	driver.findElement(By.xpath("//*[@id=\"reportBugLog15\"]")).click();
	driver.findElement(By.xpath("//*[@id=\"submit-bug-report-5\"]")).click();
	
	//Thread.sleep(5000);
	//Thread.sleep(3000);
	WebDriverWait wait5a=new WebDriverWait(driver,Duration.ofSeconds(30));
	WebElement videoplay5=driver.findElement(By.xpath("//*[@id=\"log-form-group-5\"]/div/div[2]/div/a/img"));
	wait5a.until(ExpectedConditions.invisibilityOf(videoplay5));
	
	
	Screenshot.screenshotcall("ReportBugsPage", "1.Report 5");
	
	System.out.println("Bug5 is reported through Report Page and screenshot is taken for visual confirmation");
	
	System.out.println("All 5 bugs is reported through Report Bug Page Successfully");
	
	
	
	
}




}
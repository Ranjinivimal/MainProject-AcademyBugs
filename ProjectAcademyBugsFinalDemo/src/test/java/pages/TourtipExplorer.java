package pages;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TourtipExplorer {
	
	private WebDriver driver;
	
	public TourtipExplorer(WebDriver driver) {
		this.driver=driver;
		
	}
	public void tourtipcall() throws InterruptedException, IOException
	{
		System.out.println("Tour of the AcademyBug Page starts");
	FindBugsPage Screenshot=new FindBugsPage(driver);
	Screenshot.screenshotcall("TourTipExplorer", "Img1");
	driver.findElement(By.xpath("//*[@id=\"TourTip0\"]/div/div[2]/button")).click();
	Thread.sleep(2000);
	Screenshot.screenshotcall("TourTipExplorer", "Img2");
	driver.findElement(By.xpath("//*[@id=\"TourTip1\"]/div/div[2]/button[2]")).click();
	Thread.sleep(2000);
	Screenshot.screenshotcall("TourTipExplorer", "Img3");
	driver.findElement(By.xpath("//*[@id=\"TourTip2\"]/div/div[2]/button[2]")).click();
	Thread.sleep(2000);
	Screenshot.screenshotcall("TourTipExplorer", "Img4");
	driver.findElement(By.xpath("//*[@id=\"TourTip3\"]/div/div/button[2]")).click();
	Thread.sleep(2000);
	Screenshot.screenshotcall("TourTipExplorer", "Img5");
	driver.findElement(By.xpath("//*[@id=\"TourTip4\"]/div/div[2]/button[2]")).click();
	Thread.sleep(2000);
	Screenshot.screenshotcall("TourTipExplorer", "Img6");
	driver.findElement(By.xpath("//*[@id=\"TourTip5\"]/div/div[2]/button[2]")).click();
	Thread.sleep(2000);
	Screenshot.screenshotcall("TourTipExplorer", "Img7");
	driver.findElement(By.xpath("//*[@id=\"TourTip6\"]/div/div/button[2]")).click();
	Thread.sleep(2000);
	Screenshot.screenshotcall("TourTipExplorer", "Img8");
	driver.findElement(By.xpath("//*[@id=\"TourTip7\"]/div/div[2]/button[2]")).click();
	Thread.sleep(2000);
	Screenshot.screenshotcall("TourTipExplorer", "Img9");
	driver.findElement(By.xpath("//*[@id=\"TourTip8\"]/div/div/button[2]")).click();
	Thread.sleep(2000);
	Screenshot.screenshotcall("TourTipExplorer", "Img10");
	driver.findElement(By.xpath("//*[@id=\"TourTip9\"]/div/div[2]/button[2]")).click();
	Thread.sleep(2000);
	Screenshot.screenshotcall("TourTipExplorer", "Img11");
	driver.findElement(By.xpath("//*[@id=\"TourTip10\"]/div/div/button[1]")).click();
	System.out.println("Previous page and next page naviagtions checked..");
	Thread.sleep(2000);
	driver.findElement(By.xpath("//*[@id=\"TourTip9\"]/div/div[2]/button[2]")).click();
	driver.findElement(By.xpath("//*[@id=\"TourTip10\"]/div/div/button[2]")).click();
	Thread.sleep(2000);
	System.out.println("Tour of the AcademyBug Page finished and screenshots are saved for confirmation");
	
}
}

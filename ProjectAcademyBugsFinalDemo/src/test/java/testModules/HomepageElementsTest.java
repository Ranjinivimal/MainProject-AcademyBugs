package testModules;

import org.testng.annotations.Test;

import initialization.Pageload;
import pages.Homepage;

public class HomepageElementsTest extends Pageload{
	@Test
	public void  mainTest() throws InterruptedException {
		System.out.println("Calling mainpage elements test");
		Homepage mainElement=new Homepage(driver);
		mainElement.homepageelementscheck();
		
		
	}
	

}

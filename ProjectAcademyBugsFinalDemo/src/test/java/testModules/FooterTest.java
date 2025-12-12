package testModules;

import org.testng.annotations.Test;

import initialization.Pageload;
import pages.Homepage;

public class FooterTest extends Pageload{
	@Test
	
	public void footertestcall() {
		System.out.println("Calling footer test");
		Homepage footer=new Homepage(driver);
		footer.footercheck();
		
	}

}

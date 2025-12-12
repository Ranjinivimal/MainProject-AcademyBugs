package testModules;


import org.testng.annotations.Test;

import initialization.Pageload;
import pages.Homepage;

public class HeaderTest extends Pageload{
	@Test
	
	public void headerTestcall() throws InterruptedException
	{
		System.out.println("Calling headertest");
		Homepage header=new Homepage(driver);
		header.headercheck();
		
		
	}

}

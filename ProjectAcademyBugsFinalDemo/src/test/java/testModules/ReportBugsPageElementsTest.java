package testModules;

import java.io.IOException;

import org.testng.annotations.Test;

import initialization.Pageload;
import pages.ReportBugsPage;

public class ReportBugsPageElementsTest extends Pageload{
	
	//practice bugreport1
	@Test
	
	public void reportpage() throws IOException, InterruptedException
	{
		ReportBugsPage report=new ReportBugsPage(driver);
		report.reportdemo();
		
	}

}

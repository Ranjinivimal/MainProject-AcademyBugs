package testModules;

import java.io.IOException;

//import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import initialization.Pageload;
import pages.TourtipExplorer;

public class TourtipExplorerTest extends Pageload{
	@Test

	public void Tourtiptest() throws InterruptedException, IOException
	{
		TourtipExplorer test=new TourtipExplorer(driver);
		test.tourtipcall();
	}
	

}

package testModules;

import java.io.IOException;

//import org.openqa.selenium.By;
import org.testng.annotations.Test;

import initialization.Pageload;
import pages.TypesofBugsPage;

public class TypesofBugsElementsTest extends Pageload{
	@Test
	
	public void bugtypetest() throws InterruptedException, IOException
	{
		System.out.println("Calling the Types of Bugs Page Test");
		TypesofBugsPage testcall=new TypesofBugsPage(driver);
		testcall.testbugs();
		
		
		
	}

}

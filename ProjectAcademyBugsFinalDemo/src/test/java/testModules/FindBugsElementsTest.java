package testModules;

import java.io.IOException;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import initialization.Pageload;
import pages.FindBugsPage;

public class FindBugsElementsTest extends Pageload{
	
	@DataProvider(name="existinguser")
	
	public Object[][]getData()
	{
		
		return new Object[][]
				
			{
			{"tester@yopmail.com","Password@123"},
			{"tester@newmail.com","password@123"}};
	}
@DataProvider(name="newuser")
	
	public Object[][]getData1()
	{
		
		return new Object[][]
				
			{
			{"AutoTester","New","autotester@newmail.com","autotester@newmail.com","password@123","password@123"},
			{"AutoTester19","New19","autotester19@new1mail.com","autotester19@new1mail.com","password@123","password@123"}};
	}

		@Test(priority=1)
		
	public void BugDemo1() throws IOException, InterruptedException {
		//Bug1
		FindBugsPage Bug1=new FindBugsPage(driver);
		Bug1.demo1();
		}
		
		@Test(priority=2)
		public void BugDemo2() throws IOException, InterruptedException {
		//Bug2_Positive Testcase
		FindBugsPage Bug2=new FindBugsPage(driver);
		Bug2.demo2();
		}
		@Test(priority=3)
		public void BugDemo2b() throws IOException, InterruptedException
		{
			//Bug2_Negative Testcase
			FindBugsPage Bug2b=new FindBugsPage(driver);
			Bug2b.demo2b();
		}
		@Test(priority=4)
		public void BugDemo3() throws IOException, InterruptedException
		{
			//Bug3
			FindBugsPage Bug3=new FindBugsPage(driver);
			Bug3.demo3();
		}
		@Test(priority=5)
		public void BugDemo4() throws IOException, InterruptedException
		{
			//Bug4_Positive Testcase
			FindBugsPage Bug4=new FindBugsPage(driver);
			Bug4.demo4();
		}
		@Test(priority=6)
		public void BugDemo4b() throws IOException, InterruptedException
		{
			//Bug4_Negative Testcase
			FindBugsPage Bug4b=new FindBugsPage(driver);
			Bug4b.demo4b();
		}
	@Test(priority=7)
	public void BugDemo5() throws IOException, InterruptedException
	{
		//Bug5
		FindBugsPage Bug5=new FindBugsPage(driver);
		Bug5.demo5();
		//Bug5.screenshotcall("demo5", "test");
		
	}
		
	@Test(priority=8)//,dataProvider="existinguser")	
	public void BugDemo6() throws IOException, InterruptedException
	{
		FindBugsPage Bug6=new FindBugsPage(driver);
		Bug6.demo6();	
	}
	@Test(priority=9)
	public void BugDemo7() throws InterruptedException, IOException
	{
		FindBugsPage Bug7=new FindBugsPage(driver);
	Bug7.demo7();
		
	}
	@Test(priority=10)
	public void BugDemo8() throws InterruptedException, IOException
	{
		FindBugsPage Bug8=new FindBugsPage(driver);
	Bug8.demo8();
		
	}
	@Test(priority=11)
	public void BugDemo9() throws InterruptedException, IOException
	{
		FindBugsPage Bug9=new FindBugsPage(driver);
	Bug9.demo9();
		
	}
	@Test(priority=12)
	public void BugDemo10() throws InterruptedException, IOException
	{
		FindBugsPage Bug10=new FindBugsPage(driver);
	Bug10.demo10();
		
	}
	@Test(priority=13)
	public void BugDemo11() throws InterruptedException, IOException
	{
		FindBugsPage Bug11=new FindBugsPage(driver);
	Bug11.demo11();
		
	}
	@Test(priority=14)
	public void BugDemo12() throws InterruptedException, IOException
	{
		FindBugsPage Bug12=new FindBugsPage(driver);
	Bug12.demo12();
		
	}
	@Test(priority=15)
	public void BugDemo13() throws InterruptedException, IOException
	{
		FindBugsPage Bug13=new FindBugsPage(driver);
	Bug13.demo13();
		
	}
	@Test(priority=16)
	public void BugDemo14() throws InterruptedException, IOException
	{
		FindBugsPage Bug14=new FindBugsPage(driver);
	Bug14.demo14();
		
	}
	
	@Test(priority=17)
	public void BugDemo15() throws InterruptedException, IOException
	{
		FindBugsPage Bug15=new FindBugsPage(driver);
	Bug15.demo15();
		
	}
	@Test(priority=18)
	public void BugDemo16() throws InterruptedException, IOException
	{
		FindBugsPage Bug16=new FindBugsPage(driver);
	Bug16.demo16();
		
	}
	@Test(priority=19)
	public void BugDemo17() throws InterruptedException, IOException
	{
		FindBugsPage Bug17=new FindBugsPage(driver);
	Bug17.demo17();
		
	}
	@Test(priority=20)
	public void BugDemo18() throws InterruptedException, IOException
	{
		FindBugsPage Bug18=new FindBugsPage(driver);
	Bug18.demo18();
		
	}
	@Test(priority=21)
	public void BugDemo19() throws InterruptedException, IOException
	{
		FindBugsPage Bug19=new FindBugsPage(driver);
	Bug19.demo19();
		
	}
	
	@Test(priority=22)
	public void BugDemo20() throws InterruptedException, IOException
	{
		FindBugsPage Bug20=new FindBugsPage(driver);
	Bug20.demo20();
		
	}
	@Test(priority=23)
	public void BugDemo21() throws InterruptedException, IOException
	{
		FindBugsPage Bug21=new FindBugsPage(driver);
	Bug21.demo21();
		
	}
	@Test(priority=24)
	public void BugDemo22() throws InterruptedException, IOException
	{
		FindBugsPage Bug22=new FindBugsPage(driver);
	Bug22.demo22();
		
	}
	@Test(priority=25)
	public void BugDemo23() throws IOException, InterruptedException
	{
		FindBugsPage Bug23=new FindBugsPage(driver);
		Bug23.demo23();
		//Bug23.purchasecheckout();
	}
	@Test(priority=26)
	public void cartflowdemo() throws InterruptedException, IOException
	{
		FindBugsPage cartflow=new FindBugsPage(driver);
		cartflow.cartflow();
		cartflow.negativecartflow();
		
	}
	@Test(priority=27,dataProvider="newuser")
	public void signup(String firstname,String lastname,String email,String email2,String password,String password2) throws InterruptedException, IOException
	{
		FindBugsPage signup=new FindBugsPage(driver);
		signup.signupdemo(firstname,lastname,email,email2,password,password2);
	}

		
		@Test(priority=28,dataProvider="existinguser")
		public void signinDemo(String email,String password) throws InterruptedException, IOException
		{
			FindBugsPage signin=new FindBugsPage(driver);
			signin.signindemo(email,password);
		}
@Test(priority=29)
	
	public void ContentCheck()
	{
		FindBugsPage CC=new FindBugsPage(driver);
		CC.contentcheck();
	}

@Test(priority=30)
public void sortingcheck() throws InterruptedException
{
	FindBugsPage Sort=new FindBugsPage(driver);
	Sort.callsort();
	
}
}
	


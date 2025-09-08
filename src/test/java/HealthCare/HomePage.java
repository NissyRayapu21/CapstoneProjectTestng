package HealthCare;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HomePage {
	WebDriver driver;
	@BeforeMethod
	public void Login() {
		driver = new ChromeDriver();
		driver.get("https://westfloridaahec.org/");
		driver.manage().window().maximize();
	}
	@AfterMethod
	public void Close() {
	driver.close();
	}

	@Test
	public void HomeProgNavi() throws InterruptedException {
		Thread.sleep(1000);
		driver.findElement(By.xpath("//h2[normalize-space()='QUIT TOBACCO']")).click();
		Thread.sleep(1000);
		WebElement qt = driver.findElement(By.xpath("//h1[normalize-space()='Quit Tobacco']"));
		if(qt.isDisplayed()) {
			System.out.println("Navigated to required page");
		}else {
			System.out.println("Page not opened!");
		}
		
	
	}
	
	@Test(priority=1)
	public void HomePageNavi2() throws InterruptedException {
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[@aria-label='dismiss cookie message']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//h2[normalize-space()='Health Insurance Navigation']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//h2[normalize-space()='Educating Towards a Healthier Community'])[1]"));
		Thread.sleep(1000);
		String at = driver.getTitle();
		System.out.println("result = "+  at);
		String et=("Navigators - West Florida Area Health Education Center, Inc");
		Assert.assertEquals(at,et);
		
	}
	
	@Test(priority=2)
	public void HomePageSearch() throws InterruptedException {
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@type='search']")).sendKeys("Books");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//span[contains(text(),'Books')])[1]")).click();
		Thread.sleep(1000);
		WebElement bk = driver.findElement(By.xpath("//h1[normalize-space()='Books']"));
		if(bk.isDisplayed()) {
			System.out.println("Search-Navigated to books page");
		}else {
			System.out.println("page not found");
		}
		
	}
	
	
	@Test(priority=3)
	public void HomeAbout() throws InterruptedException {
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//a[@aria-label='dismiss cookie message']")).click();
		Thread.sleep(1000);
	    WebElement ab=	driver.findElement(By.xpath("(//div[@class='icon'])[7]"));
	    Actions act = new Actions(driver);
	    act.scrollToElement(ab).perform();
        ab.click();
        Thread.sleep(1000);
				
		WebElement about = driver.findElement(By.xpath("//h1[normalize-space()='Board of Directors']"));
		if(about.isDisplayed()) {
			System.out.println("Navigated to about us page");
		}else {
			System.out.println("No navigation happens");
		}
		
	}
	@Test
	public void FacebookError() throws InterruptedException {
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[@aria-label='dismiss cookie message']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//h2[normalize-space()='FACEBOOK'])[1]")).click();
		Thread.sleep(1000);
		WebElement error = driver.findElement(By.xpath("(//h2[normalize-space()='Oops, This Page Could Not Be Found!'])[1]"));
	    if(error.isDisplayed()) {
	    	System.out.println("Giving error- Facebook Page not found");
	    }else {
	    	System.out.println("Navigated to facebook page");
	    }
	
	
	}
	
}



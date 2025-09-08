package HealthCare;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Programs {
	
	WebDriver driver;
	@BeforeMethod
	public void Login() {
		driver = new ChromeDriver();
		driver.get("https://westfloridaahec.org/");
	}
	@AfterMethod
	public void Close() {
		driver.close();
	}
	
	@Test
	public void Pro1() throws InterruptedException {
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[@id='menu-item-264'])[1]")).click();
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//li[@id='menu-item-344'])[1]")).click();
		Thread.sleep(2000);
		WebElement tb = driver.findElement(By.xpath("(//h1[normalize-space()='Tobacco'])[1]"));
		if(tb.isDisplayed()) {
			System.out.println("Tobacco Title displayed");
		}else {
			System.out.println("Not displayed");
		}
		driver.findElement(By.xpath("//a[@aria-label='dismiss cookie message']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//h2[normalize-space()='SYSTEMS CHANGE'])[1]")).click();
		Thread.sleep(2000);
		WebElement help = driver.findElement(By.xpath("(//p[normalize-space()='HELP YOUR PATIENTS QUIT!'])[1]"));
		Thread.sleep(2000);
		Actions act = new Actions(driver);
		act.moveToElement(help).perform();  
		Thread.sleep(2000);
		
        if(help.isDisplayed()) {
        	System.out.println("Tobacco-help available");
        }else {
        	System.out.println("no help");
        }
	}
	
	@Test(priority=0)
	public void Pro2() throws InterruptedException {
		driver.manage().window().maximize();
		Thread.sleep(1000);
        driver.findElement(By.xpath("(//li[@id='menu-item-264'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//li[@id='menu-item-1572'])[1]")).click();
		Thread.sleep(1000);
		WebElement ci = driver.findElement(By.xpath("(//img[@title='Covering-FL-Final-01'])[1]"));
		if(ci.isDisplayed()) {
			System.out.println("covering florida image displayed");
		}else {
			System.out.println("not displayed");
		}
		Thread.sleep(2000);
	}
		
/*		driver.findElement(By.xpath("//a[normalize-space()='Medicaid and CHIP']")).click();
		Thread.sleep(3000);
		
		WebElement chip = driver.findElement(By.xpath("//a[@class='ds-c-vertical-nav__label'][normalize-space()='Get Coverage']"));
	    if(chip.isDisplayed()) {
	    	System.out.println("Patient can access medicaid chip ");
	    }else {
	    	System.out.println("no access");
	    }
	} 
	  driver.findElement(By.xpath("(//div[@id='Buttons'])[1]")).click();
	 
		Thread.sleep(1000);
		driver.findElement(By.xpath("//label[@data-runtime-class-q-checked='runtime.Choices.2.Selected'")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input=[@title='Continue']")).click();
	    Thread.sleep(10000);
		driver.findElement(By.xpath("//input=[@title='Continue']")).click(); */
		
	
	@Test(priority=1)
	public void Pro3() throws InterruptedException {
		driver.manage().window().maximize();
		Thread.sleep(1000);
        driver.findElement(By.xpath("(//li[@id='menu-item-264'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//li[@id='menu-item-280'])[1]")).click();
		Thread.sleep(1000);
		WebElement as = driver.findElement(By.xpath("(//h3[contains(text(),'The Scholars Program is nationally recognized and ')])[1]"));
		if(as.isDisplayed()) {
			System.out.println("programs content displayed");
		}else {
			System.out.println("not displayed");
		}
	
	}
	@Test(priority=2)
	public void service() throws InterruptedException {
		driver.manage().window().maximize();
		Thread.sleep(1000);
        driver.findElement(By.xpath("//li[@id='menu-item-331']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//li[@id='menu-item-330']")).click();
		Thread.sleep(1000);
		WebElement ser = driver.findElement(By.xpath("//p[contains(text(),'West Florida AHEC supports local health care by pr')]"));
		if(ser.isDisplayed()) {
			System.out.println("service navigation working fine");
		}else {
			System.out.println("not displayed");
		}
	
	
	} 
}



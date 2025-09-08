package HealthCare;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import org.testng.annotations.Test;


public class RegLog {
	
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
		
		@Test(groups= {"Sanity","Regression"})
		public void RegValid() throws InterruptedException {
			driver.manage().window().maximize();
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("//li[@class='menu-item fusion-dropdown-menu menu-item-has-children fusion-custom-menu-item fusion-menu-login-box']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//a[normalize-space()='Register']"));
			Thread.sleep(1000);
			driver.findElement(By.xpath("//input[@id='reg_username']")).sendKeys("Apple");
			//Thread.sleep(1000);
			driver.findElement(By.xpath("//input[@id='reg_email']")).sendKeys("apple@gmail.com");
			//Thread.sleep(1000);
			driver.findElement(By.xpath("//input[@id='reg_password']")).sendKeys("apple!@#$%12345");
			Thread.sleep(8000);
		    WebElement reg=	driver.findElement(By.xpath("//button[normalize-space()='Register']"));
		    if(reg.isEnabled()) {
		    	System.out.println("Register button is not working-sanity,regression");
		    }else {
		    	System.out.println("Registration successfull");
		    }
			Thread.sleep(1000);
			
	
	}

		@Test(groups= {"Regression"})
		public void LogValid() throws InterruptedException {
			driver.manage().window().maximize();
			Thread.sleep(1000);
			driver.findElement(By.xpath("//li[@class='menu-item fusion-dropdown-menu menu-item-has-children fusion-custom-menu-item fusion-menu-login-box']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//input[@id='username']")).sendKeys("jessy@mail.com");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//input[@id='password']")).sendKeys("jes!@#$%21");
			Thread.sleep(1000);
		    WebElement log =driver.findElement(By.xpath("//button[normalize-space()='Log in']"));
			if(log.isEnabled()) {
			System.out.println("Login button is not working-regression");
		    }else{
			System.out.println("Login successfully");
		}
		}
		
		@Test
		public void InalidLogin() throws InterruptedException {
			driver.manage().window().maximize();
			Thread.sleep(1000);
			driver.findElement(By.xpath("//li[@class='menu-item fusion-dropdown-menu menu-item-has-children fusion-custom-menu-item fusion-menu-login-box']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//input[@id='username']")).sendKeys("jessy@mail.com");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//input[@id='password']")).sendKeys("jes");
			Thread.sleep(1000);
		    WebElement log =driver.findElement(By.xpath("//button[normalize-space()='Log in']"));
			if(log.isEnabled()) {
			System.out.println("Login button is not working-regression-invalid");
		    }else{
			System.out.println("Invalid Credentials");
		}
			
		}

}



package HealthCare;



	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.annotations.AfterMethod;
	import org.testng.annotations.BeforeMethod;
	import org.testng.annotations.Test;

	public class Forms {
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
		public void HAgingForm() throws InterruptedException {
			driver.manage().window().maximize();
			Thread.sleep(1000);
			driver.findElement(By.xpath("(//li[@id='menu-item-264'])[1]")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//li[@id='menu-item-534']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//a[normalize-space()='CLICK HERE TO REGISTER NOW']")).click();
			Thread.sleep(8000);
			driver.findElement(By.xpath("//input[@id='cog-input-auto-0']")).sendKeys("OMG");
			Thread.sleep(1000);
			driver.findElement(By.xpath("//input[@id='cog-input-auto-1']")).sendKeys("Apple");
			Thread.sleep(1000);
			driver.findElement(By.xpath("//input[@id='cog-1']")).sendKeys("9876543211");
			Thread.sleep(1000);
			driver.findElement(By.xpath("//input[@id='cog-2']")).sendKeys("apple@gmail.com");
			Thread.sleep(1000);
			driver.findElement(By.xpath("//label[@style='order: 0; align-items: flex-start;']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//label[@role='radio'])[1]")).click();
			Thread.sleep(1000);
			driver.findElement(By.xpath("(//label[@class='el-radio cog-checkable__item cog-choice-option is-checked'])[1]")).click();
			Thread.sleep(1000);  
			driver.findElement(By.xpath("(//input[@id='cog-6'])[1]")).sendKeys("A community center, church, or other organization looking to host classes at my own site");
			Thread.sleep(1000);
			driver.findElement(By.xpath("//textarea[@id='cog-7']")).sendKeys("social media");
			Thread.sleep(1000);
			driver.findElement(By.xpath("(//label[@class='el-checkbox cog-choice-option'])[1]")).click();
			Thread.sleep(1000);
			driver.findElement(By.xpath("//button[@type='submit']")).click();
			Thread.sleep(2000);
			WebElement msg = driver.findElement(By.xpath("//div[@class='cog-confirmation__message cog-content cog-html cog-input']"));
			if(msg.isDisplayed()) {
				System.out.println("Form Submitted Successfully");
			}else {
				System.out.println("Not submitted");
			}
			Thread.sleep(2000);
			
		}
		
	}
		

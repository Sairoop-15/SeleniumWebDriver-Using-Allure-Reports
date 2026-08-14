package com.CICDJenkinsTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class JenkinsCICDTest {
	
	WebDriver driver;
	
	@Test(priority = 0)
	public void demoBlaze() {
		driver = new ChromeDriver();
		driver.get("https://www.demoblaze.com/");
		driver.manage().window().maximize();
		
		String BrowserTitle = driver.getTitle();
		System.out.println(BrowserTitle);
		
		String BrowserUrl = driver.getCurrentUrl();
		System.out.println(BrowserUrl);
		
		driver.quit();
	}
	
	@Test(priority = 1)
	public void altoroMutual() {
		driver = new ChromeDriver();
		driver.get("http://testfire.net/");
		driver.manage().window().maximize();
		
		String BrowserTitle = driver.getTitle();
		System.out.println(BrowserTitle);
		
		String BrowserUrl = driver.getCurrentUrl();
		System.out.println(BrowserUrl);
		
		driver.quit();
	}
	
	@Test(priority = 2)
	public void facebook() {
		driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
		driver.manage().window().maximize();
		String BrowserTitle = driver.getTitle();
		System.out.println(BrowserTitle);
		
		String BrowserUrl = driver.getCurrentUrl();
		System.out.println(BrowserUrl);
		
		driver.quit();
	}
	
	@Test(priority = 3)
	public void amazon() {
		driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		
		driver.manage().window().maximize();
		String BrowserTitle = driver.getTitle();
		System.out.println(BrowserTitle);
		
		String BrowserUrl = driver.getCurrentUrl();
		System.out.println(BrowserUrl);
		
		driver.quit();
	}
	
	@Test(priority = 4)
	public void demoBlaze1() {
		driver = new EdgeDriver();
		driver.get("https://www.demoblaze.com/");
		driver.manage().window().maximize();
		
		String BrowserTitle = driver.getTitle();
		System.out.println(BrowserTitle);
		
		String BrowserUrl = driver.getCurrentUrl();
		System.out.println(BrowserUrl);
		
		driver.quit();
	}
	
	@Test(priority = 5)
	public void altoroMutual1() {
		driver = new EdgeDriver();
		driver.get("http://testfire.net/");
		driver.manage().window().maximize();
		
		String BrowserTitle = driver.getTitle();
		System.out.println(BrowserTitle);
		
		String BrowserUrl = driver.getCurrentUrl();
		System.out.println(BrowserUrl);
		
		driver.quit();
	}
	
	@Test(priority = 6)
	public void facebook1() {
		driver = new EdgeDriver();
		driver.get("https://www.facebook.com/");
		
		driver.manage().window().maximize();
		String BrowserTitle = driver.getTitle();
		System.out.println(BrowserTitle);
		
		String BrowserUrl = driver.getCurrentUrl();
		System.out.println(BrowserUrl);
		
		driver.quit();
	}
	
	@Test(priority = 7)
	public void amazon1() {
		driver = new EdgeDriver();
		driver.get("https://www.amazon.in/");
		
		driver.manage().window().maximize();
		String BrowserTitle = driver.getTitle();
		System.out.println(BrowserTitle);
		
		String BrowserUrl = driver.getCurrentUrl();
		System.out.println(BrowserUrl);
		
		driver.quit();
	}
	
	@Test(priority = 8)
	public void flipkart() {
		driver = new EdgeDriver();
		driver.get("https://www.flipkart.com/");
		
		driver.manage().window().maximize();
		String BrowserTitle = driver.getTitle();
		System.out.println(BrowserTitle);
		
		String BrowserUrl = driver.getCurrentUrl();
		System.out.println(BrowserUrl);
		
		driver.quit();
	}
	
	@Test(priority = 9)
	public void flipkart1() {
		driver = new FirefoxDriver();
		driver.get("https://www.flipkart.com/");

		driver.manage().window().maximize();
		String BrowserTitle = driver.getTitle();
		System.out.println(BrowserTitle);

		String BrowserUrl = driver.getCurrentUrl();
		System.out.println(BrowserUrl);

		driver.quit();
	}

	@Test(priority = 10)
	public void myntra() {
		driver = new FirefoxDriver();
		driver.get("https://www.myntra.com/");

		driver.manage().window().maximize();
		String BrowserTitle = driver.getTitle();
		System.out.println(BrowserTitle);

		String BrowserUrl = driver.getCurrentUrl();
		System.out.println(BrowserUrl);

		driver.quit();
	}

	@Test(priority = 11)
	public void ajio() {
		driver = new FirefoxDriver();
		driver.get("https://www.ajio.com/");

		driver.manage().window().maximize();
		String BrowserTitle = driver.getTitle();
		System.out.println(BrowserTitle);

		String BrowserUrl = driver.getCurrentUrl();
		System.out.println(BrowserUrl);

		driver.quit();
	}
	
}
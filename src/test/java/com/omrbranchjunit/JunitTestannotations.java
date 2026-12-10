package com.omrbranchjunit;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.jspecify.annotations.Nullable;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;



public class JunitTestannotations extends BaseClass {

	static WebDriver driver;
	
	@BeforeClass
	public static void beforeClass() {
		driver=new ChromeDriver();
		driver.get("https://www.omrbranch.com/");
		driver.manage().window().maximize();
	}
	
	@AfterClass
	public static void afterClass() {
     driver.quit();
	}
	@Before
	private void beforeClasses() {
		// TODO Auto-generated method stub
		}
	
	@Test
	public void login() throws InterruptedException {
		WebElement txtEmail = driver.findElement(By.id("email"));
		txtEmail.sendKeys("kalaiarsan2804@gmail.com");
		
		//exp kalaiarsan2804@gmail.com--> get the value from text box
		String actUserName = txtEmail.getDomProperty("value");
		Assert.assertEquals("Verify the Uname textbox", "kalaiarsan2804@gmail.com",actUserName);
		
		WebElement txtPassword = driver.findElement(By.id("pass"));
		txtPassword.sendKeys("Greens@2026");
		
		//exp Greens@2026
		String actPassword = txtPassword.getDomProperty("value");
		Assert.assertEquals("Verify the Upassword", "Greens@2026",actPassword);
		
		WebElement btnLogin = driver.findElement(By.xpath("//button[@value='login']"));
		btnLogin.click();
		
		WebElement btnTextErromsg = driver.findElement(By.xpath("//b[contains(text(),'User does not exist')]"));
		String required = btnTextErromsg.getText();
		
		boolean contains = required.contains("User");
		Assert.assertTrue("Verify after login error msg", contains);	
		
		Thread.sleep(2000);
        WebElement greetMsg = driver.findElement(By.xpath("//a[@data-testid = 'username']"));
        String text = greetMsg.getText();
        
        boolean contains2 = text.contains("Welcome");
        Assert.assertTrue("Greetings is there", contains2);
	}
	
	@Before
	public void beforeMethod() throws IOException {
     TakesScreenshot screenshot=(TakesScreenshot) driver;
     File s=screenshot.getScreenshotAs(OutputType.FILE);
     FileUtils.copyFile(s, new File("C:\\Users\\Lenovo\\Pictures\\Screenshots\\Media\\Before.png"));
	}
	
	@After
	public void afterMethod() throws IOException {
     TakesScreenshot screenshot=(TakesScreenshot) driver;
     File s=screenshot.getScreenshotAs(OutputType.FILE);
     FileUtils.copyFile(s, new File("C:\\Users\\Lenovo\\Pictures\\Screenshots\\Media\\After.png"));
	}
	
}

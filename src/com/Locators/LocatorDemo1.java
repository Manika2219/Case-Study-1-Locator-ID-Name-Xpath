package com.Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;


public class LocatorDemo1 {
	@Test
	public void IDLocatorExample() 
	{
		System.setProperty("webdriver.chrome.driver", "C:\\SeleniumCompleteProgram\\Locators in Selenium\\Chrome Browser Jars\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.easycalculation.com/");
		driver.manage().window().maximize();
		driver.navigate().to("https://www.easycalculation.com/date-day/age-calculator.php");
		
		driver.findElement(By.id("i21")).sendKeys("19");
		driver.findElement(By.id("i22")).sendKeys("11");
		driver.findElement(By.id("i23")).sendKeys("2003");
		
	    driver.findElement(By.xpath("//input[@name='but']")).click();
	  
	    String ageText = driver.findElement(By.id("r1")).getText();
        if (ageText == null || ageText.trim().isEmpty()) {
            ageText = driver.findElement(By.id("r1")).getAttribute("value");
        }
		System.out.println("Calculated Age: "+ageText);
	    
	//	driver.quit();
		
		
	}
}

package com.Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CountNumberofImagesandLinkfromNaukricom {
	public static void main(String args[]) throws InterruptedException {
	WebDriver driver;
	System.setProperty("webdriver.chrome.driver", "C:\\SeleniumCompleteProgram\\Case Study 1 Locators ID Name Xpath\\Chrome Browser Jars\\chromedriver.exe");
	driver = new ChromeDriver();
    driver.manage().window().maximize();
    driver.get("https://www.naukri.com/");
	Thread.sleep(5000);
	List<WebElement> allLinks = driver.findElements(By.tagName("a"));
	System.out.println(allLinks.size());
	
	for (WebElement ele : allLinks)
	{
		System.out.println(ele.isDisplayed());
		System.out.println(ele.isEnabled());
		System.out.println(ele.getAttribute("href"));
	}
	List<WebElement> allimages = driver.findElements(By.tagName("img"));
	System.out.println("Total images on this page" + allimages.size());
	for (WebElement ele : allimages)
	{
		System.out.println("src" + ele.getAttribute("src"));
	}
	

}

}

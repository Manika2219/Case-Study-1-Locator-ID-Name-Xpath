package com.Locators;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class TagNameDemo {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\SeleniumCompleteProgram\\Locators in Selenium\\Chrome Browser Jars\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.hollandandbarrett.com/");
		driver.manage().window().maximize();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//button[@id='onetrust-accept-btn-handler']")).click();
		
		List<WebElement> allLinks=driver.findElements(By.tagName("a"));
		System.out.println(allLinks.size());
		
		for(WebElement ele: allLinks) {
			System.out.println(ele.isDisplayed());
			System.out.println(ele.isEnabled());
			System.out.println(ele.getAttribute("href"));
		}
		List<WebElement> allImages=driver.findElements(By.tagName("img"));
		System.out.println("Total Images on this page"+allImages.size());
		
		for(WebElement ele: allImages) {
			System.out.println("src"+ele.getAttribute("src"));
		}
	//	WebElement ele=allLinks.get(3);
		//ele.click();
		
	}

}

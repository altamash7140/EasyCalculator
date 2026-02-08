package com.Coforge.EasyCalculator;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class EasyCalculator {
	int total = 0;
	WebDriver driver;

	@BeforeTest
	public void login() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://www.easycalculation.com/date-day/age-calculator.php");
		driver.manage().window().maximize();
		Thread.sleep(5000);
	}

	@Test
	public void Test() throws Exception {

		driver.findElement(By.id("i21")).sendKeys("31");
		driver.findElement(By.id("i22")).sendKeys("5");
		driver.findElement(By.id("i23")).sendKeys("1978");

		driver.findElement(By.xpath("//input[@name='but']")).click();

		List<WebElement> links = driver.findElements(By.xpath("//a"));
		int linkCount = links.size();
		total = total + links.size();
		System.out.println("Number of links : " + linkCount);

		for (int i = 0; i < 10; i++) {

			System.out.println(links.get(i).getText());
			System.out.println(links.get(i).isDisplayed());
			System.out.println(links.get(i).isEnabled());
			System.out.println(links.get(i).getAttribute("href")); 
			System.out.println(links.get(i).isSelected());
			System.out.println(links.get(i).getTagName());

		}

		List<WebElement> allImg = driver.findElements(By.tagName("img"));
		System.out.println("No. of Images: " + allImg.size());
		for (int j = 0; j < 5; j++) {
			System.out.println(allImg.get(j).getText());
			System.out.println(allImg.get(j).isDisplayed());
			System.out.println(allImg.get(j).isEnabled());
			System.out.println(allImg.get(j).getAttribute("src"));
			System.out.println(allImg.get(j).isSelected());
			System.out.println(allImg.get(j).getTagName());
		}
		
		WebElement yourAge = driver.findElement(By.id("r1"));
		String ageText = yourAge.getAttribute("value");
		System.out.println("Your age is: " + ageText);
		
		WebElement yourAgeinDays = driver.findElement(By.id("r4"));
		String ageinDaysText = yourAgeinDays.getAttribute("value");
		System.out.println("Your age is in Days: " + ageinDaysText);
		
		WebElement yourAgeinHours = driver.findElement(By.id("r3"));
		String ageinHoursText = yourAgeinHours.getAttribute("value");
		System.out.println("Your age is in Hours: " + ageinHoursText);
		
		WebElement yourAgeinMinutes = driver.findElement(By.id("r2"));
		String ageinMinutesText = yourAgeinMinutes.getAttribute("value");
		System.out.println("Your age is in Minutes: " + ageinMinutesText);

		
	}

	@AfterTest
	public void logout() {
		driver.findElement(By.xpath("//input[@value='Reset']")).click();
		driver.quit();
	}
}
package org.facebook;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DayOne {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new FirefoxDriver();
		
		driver.get("https://www.facebook.com/");
		
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		
		WebElement email = driver.findElement(By.name("email"));
		email.sendKeys("vikashrajk20@gmail.com");
		Thread.sleep(1000);
		

		WebElement pass = driver.findElement(By.name("pass"));
		pass.sendKeys("vikash@2002");
		Thread.sleep(1000);
		
		WebElement login = driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div/div/div/div[1]/div/div/div/div[1]/div/div[3]/div/div/div/div/div/div/div/div/div[2]/form/div/div[1]/div/div[3]/div/div/div"));
		login.click();
		

		

		
		
		
	}
}

package Selinium.seliniumday3;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class loginandlogout {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://online.actitime.com/tcs2");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.id("username")).sendKeys("osurisunitha56@gmail.com");
		driver.findElement(By.name("pwd")).sendKeys("%WzLd%qn");
		driver.findElement(By.cssSelector("input[name=\"remember\"]")).click();
		driver.findElement(By.xpath("//a[@id=\"loginButton\"]")).click();
		driver.findElement(By.id("logoutLink")).click();
	Thread.sleep(2000);
		driver.close();
		
		}

}

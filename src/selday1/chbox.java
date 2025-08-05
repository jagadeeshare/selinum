package selday1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class chbox {
	public static void check() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.tutorialspoint.com/selenium/practice/check-box.php");
		WebElement checkbox = driver.findElement(By.xpath("//*[@id=\"c_bs_1\"]"));
		checkbox.click();
		WebElement boxplus = driver.findElement(By.xpath("//*[@id=\"bs_1\"]/span[1]"));
		boxplus.click();
		WebElement checkbox1 = driver.findElement(By.xpath("//*[@id=\"c_bs_2\"]"));
		checkbox1.click();
		WebElement boxplus1 = driver.findElement(By.xpath("//*[@id=\"bs_2\"]/span[1]"));
		boxplus1.click();
		driver.close();
		driver.quit();
	}
	public static void radio() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.tutorialspoint.com/selenium/practice/check-box.php");
		WebElement radio1 = driver.findElement(By.xpath("//*[@id=\"navMenus\"]/li[3]/a"));
		radio1.click();
		WebElement choose = driver.findElement(By.xpath("/html/body/main/div/div/div[2]/form/div[1]/input"));
		choose.click();
		Boolean radiocheck =choose.isEnabled();
		if (radiocheck) {
			String result = driver.findElement(By.xpath("//*[@id=\"check\"]")).getText();
			System.out.println("enabled");
			System.out.println(result);
		}
		else {
			System.out.println("not enabled");
		}
	
		
	}


	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\are.durgajagadeesh\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.tutorialspoint.com/selenium/practice/check-box.php");
	    check();
	    radio();
	  
	
	}
	
}

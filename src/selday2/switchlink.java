package selday2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class switchlink {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\are.durgajagadeesh\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.tutorialspoint.com/selenium/practice/check-box.php");
		//it will store main window address 
		String mainwindow = driver.getWindowHandle();
		driver.findElement(By.xpath("/html/body/main/div/div/div[1]/div/div[1]/div/div/ul/li[6]/a")).click();
		driver.findElement(By.xpath("/html/body/main/div/div/div[2]/p[1]/a")).click();
		Thread.sleep(2000);
		///it will go back to main window
		driver.switchTo().window(mainwindow);
		driver.findElement(By.xpath("/html/body/main/div/div/div[2]/p[3]/a")).click();
		Thread.sleep(1000);
		WebElement text = driver.findElement(By.xpath("/html/body/main/div/div/div[2]/div[1]"));
		Thread.sleep(1000);
		String t = text.getText();
		System.out.println(t);
		driver.close();
		
		

	}

}

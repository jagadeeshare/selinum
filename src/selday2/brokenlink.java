package selday2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class brokenlink {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\are.durgajagadeesh\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.tutorialspoint.com/selenium/practice/check-box.php");
		//String mainwindow1 = driver.getWindowHandle();
		driver.findElement(By.xpath("/html/body/main/div/div/div[1]/div/div[1]/div/div/ul/li[7]/a")).click();
		driver.findElement(By.xpath("/html/body/main/div/div/div[2]/p[2]/a")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div/div[2]/p[3]/a")).click();
		WebElement broken = driver.findElement(By.xpath("/html/body/main/div/h5"));
		Thread.sleep(1000);
		String x = broken.getText();
		System.out.println(x);
		Thread.sleep(1000);
		//driver.switchTo().window("mainwindow1");
		//Thread.sleep(2000);
		driver.close();
		

	}

}

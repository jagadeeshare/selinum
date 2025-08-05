package selday2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class button {

	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webdriver.chrome.driver","C:\\Users\\are.durgajagadeesh\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.tutorialspoint.com/selenium/practice/check-box.php");
		driver.findElement(By.xpath("/html/body/main/div/div/div[1]/div/div[1]/div/div/ul/li[5]/a")).click();
		driver.findElement(By.xpath("/html/body/main/div/div/div[2]/button[1]")).click();
		WebElement action1 = driver.findElement(By.xpath("/html/body/main/div/div/div[2]/button[2]"));
		Actions action = new Actions(driver);
		action.contextClick(action1).perform();
		System.out.println("ight click");
		Thread.sleep(2000);
		WebElement action2= driver.findElement(By.xpath("/html/body/main/div/div/div[2]/button[3]"));
		action.doubleClick(action2).perform();
		System.out.println("doubleclick");
		String x = action2.getText();
		System.out.println(x);
		

		
		
		
		

	}

}

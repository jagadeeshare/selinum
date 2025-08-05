package selday1;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class mmp {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\are.durgajagadeesh\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.makemytrip.com/");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"SW\"]/div[1]/div[2]/div[2]/div/section/span")).click();
		driver.findElement(By.xpath("//*[@id=\"fromCity\"]")).click();
		driver.findElement(By.xpath("//*[@id=\"react-autowhatever-1-section-0-item-0\"]/div/div/div/div[1]/div/p")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"toCity\"]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"react-autowhatever-1-section-0-item-4\"]")).click();
		Thread.sleep(2000);
//		System.out.println("Page Title : "+driver.getTitle());
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("//*[@id=\"SW\"]/div[1]/div[2]/div[2]/div/section/span")).click();
//		driver.findElement(By.xpath("//*[@id=\"fromCity\"]")).click();
//		driver.findElement(By.xpath("//*[@id=\"react-autowhatever-1-section-0-item-3\"]/div/div/div/div[1]/div/p")).click();
//		driver.findElement(By.xpath("//*[@id=\"toCity\"]")).click();
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("//*[@id=\"react-autowhatever-1-section-0-item-1\"]/div/div/div/div[1]/div/p")).click();
//		Thread.sleep(2000);
	}

}

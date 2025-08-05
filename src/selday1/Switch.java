package selday1;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Switch {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\are.durgajagadeesh\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/");
		driver.findElement(By.xpath("//*[@id=\"content\"]/ul/li[22]/a")).click();
     	driver.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[2]/a")).click();
		WebElement x = driver.findElement(By.xpath("/html/body/div[4]/div/div/div[2]/p"));
		String text=x.getText();
     	System.out.println(text);
//		WebElement iframe = driver.findElement(By.xpath("/html/body/div[4]/div/div/div[2]/p"));
//		String text = iframe.getText();
//		System.out.println(text);
//		
		

		// TODO Auto-generated method stub

	}

}

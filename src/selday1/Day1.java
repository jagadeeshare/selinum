package selday1;
import org.openqa.selenium.By;
//import org.openqa.selenium.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class Day1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","C:\\Users\\are.durgajagadeesh\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		// this line is used to maximize the screen
		driver.manage().window().maximize();
		driver.get("https://accounts.google.com/v3/signin/identifier?ifkv=AdBytiPNmscTyl_DkSBGKC64OqKXXcJccqB2SBBEnC4FUGIivxONhq9eljO0NUvsOHUdfZDqVBGa&flowName=GlifWebSignIn&flowEntry=ServiceLogin&dsh=S1143681554%3A1753185828008376");
		Thread.sleep(2000);
		WebElement gfg= driver.findElement(By.xpath("//*[@id=\"yDmH0d\"]/c-wiz/div/div[1]/c-wiz/div/svg"));
		gfg.click();
		Thread.sleep(5000);
		driver.close();	
		}

}

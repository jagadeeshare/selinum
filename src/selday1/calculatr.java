package selday1;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class calculatr {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\are.durgajagadeesh\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testsheepnz.github.io/BasicCalculator.html");
		//selections
		WebElement prototype=driver.findElement(By.xpath("//*[@id=\"selectBuild\"]"));
		Select select =new Select(prototype);
		select.selectByValue("2");
		WebElement first=driver.findElement(By.xpath("//*[@id=\"number1Field\"]"));
		first.click();
		first.sendKeys("21");
		WebElement second=driver.findElement(By.xpath("//*[@id=\"number2Field\"]"));
		second.click();
		second.sendKeys("22");
		WebElement operator=driver.findElement(By.xpath("//*[@id=\"selectOperationDropdown\"]"));
		Select select1=new Select(operator);
		select1.selectByIndex(1);
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"calculateButton\"]")).click();
		Thread.sleep(3000);
		
		
		
		
		
		

	}

}

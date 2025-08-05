package selday2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class webtables {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\are.durgajagadeesh\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.tutorialspoint.com/selenium/practice/check-box.php");
		driver.findElement(By.xpath("//*[@id=\"navMenus\"]/li[4]/a")).click();
		WebElement add = driver.findElement(By.xpath("/html/body/main/div/div/div[2]/form/div[1]/span[1]/button"));
		add.click();
		Thread.sleep(5000);
		String firstname = "jaggu";
		String lastname = "harsha";
		String Email = "harsha@gmail.com";
		String age = "2991";
		String salary = "988909890567890234567";
		String dept =  "CSE";
		WebElement add1  = driver.findElement(By.xpath("//*[@id=\"firstname\"]"));
		add1.sendKeys(firstname);
		driver.findElement(By.xpath("//*[@id=\"lastname\"]")).sendKeys(lastname);
		driver.findElement(By.xpath("//*[@id=\"email\"]")).sendKeys(Email);
		driver.findElement(By.xpath("//*[@id=\"age\"]")).sendKeys(age);
		driver.findElement(By.xpath("//*[@id=\"salary\"]")).sendKeys(salary);
		driver.findElement(By.xpath("//*[@id=\"deparment\"]")).sendKeys(dept);
		driver.findElement(By.xpath("//*[@id=\"RegisterForm\"]/div[2]/input")).click();
		Thread.sleep(5000);
//below line are for removing the column
		String firstname1 = "jaggu";
		String lastname1 = "harsha";
		String Email1 = "harsha@gmail.com";
		String age1 = "2991";
		String salary1 = "988909890567890234567";
		String dept1 =  "CSE";
//		driver.findElement(By.xpath("/html/body/main/div/div/div[2]/form/div[2]/table/tbody/tr[1]/td[7]/a[2]")).click();
		driver.findElement(By.xpath("/html/body/main/div/div/div[2]/form/div[2]/table/tbody/tr[2]/td[7]/a[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("/html/body/main/div/div/div[4]/div/div/form/div[1]/div[1]/div/input")).sendKeys(firstname1);
		driver.findElement(By.xpath("/html/body/main/div/div/div[4]/div/div/form/div[1]/div[2]/div/input")).sendKeys(lastname1);
		driver.findElement(By.xpath("/html/body/main/div/div/div[4]/div/div/form/div[1]/div[3]/div/input")).sendKeys(Email1);
		driver.findElement(By.xpath("/html/body/main/div/div/div[4]/div/div/form/div[1]/div[4]/div/input")).sendKeys(age1);
		driver.findElement(By.xpath("/html/body/main/div/div/div[4]/div/div/form/div[1]/div[5]/div/input")).sendKeys(salary1);
		driver.findElement(By.xpath("/html/body/main/div/div/div[4]/div/div/form/div[1]/div[6]/div/input")).sendKeys(dept1);
		Thread.sleep(4000);
		driver.findElement(By.xpath("/html/body/main/div/div/div[4]/div/div/form/div[2]/input")).click();
	

	}

}


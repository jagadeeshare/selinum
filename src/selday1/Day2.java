package selday1;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class Day2 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\are.durgajagadeesh\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://accounts.google.com/v3/signin/identifier?continue=https%3A%2F%2Fwww.google.com%2Fsearch%3Fq%3Dcreate%2Bnew%2Bgmail%2Baccount%26rlz%3D1C1GCFN_enIN1161IN1161%26oq%3Dcreate%2B%26gs_lcrp%3DEgZjaHJvbWUqBwgBEAAYgAQyBggAEEUYOTIHCAEQABiABDIKCAIQABixAxiABDIKCAMQABixAxiABDIHCAQQABiABDIKCAUQABixAxiABDIKCAYQABixAxiABDIHCAcQABiABDIKCAgQABixAxiABDIKCAkQABixAxiABNIBCTU3MTVqMGoxNagCCLACAfEFtJg0dUOPano%26sourceid%3Dchrome%26ie%3DUTF-8&ec=GAZAAQ&hl=en&ifkv=AdBytiPj_XwgmSQAIdTCIR3v_w9zqiGwO9xJQii7_yAWTPF3i9cpcvhO5d4LWFoGINTpAvqmEnSU&passive=true&flowName=GlifWebSignIn&flowEntry=ServiceLogin&dsh=S-1088889988%3A1753246928225504");
		WebElement create =driver.findElement(By.xpath("//*[@id=\"yDmH0d\"]/c-wiz/div/div[3]/div/div[2]/div/div/div[1]/div/button/span"));
		create.click()	;
		WebElement person =driver.findElement(By.xpath("//*[@id=\"yDmH0d\"]/c-wiz/div/div[3]/div/div[2]/div/div/div[2]/div/ul/li[1]/span[3]"));
		person.click();
		WebElement name = driver.findElement(By.xpath("//*[@id=\"firstName\"]"));
		String v="jagadeesh";
		name.sendKeys(v);
		WebElement nxt = driver.findElement(By.xpath("//*[@id=\"collectNameNext\"]/div/button/span"));
		nxt.click();
		Thread.sleep(3000);
		WebElement month= driver.findElement(By.xpath("//*[@id=\"month\"]/div/div[1]/div"));
		month.click();
		Thread.sleep(2000);
		WebElement m=driver.findElement(By.xpath("//*[@id=\"month\"]/div/div[2]/ul/li[4]"));
		Thread.sleep(3000);

		m.click();

	
//		driver.close();
		
		
		


	
	
	}

}

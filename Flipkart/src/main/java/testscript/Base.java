package testscript;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Base {
	public WebDriver driver;
	public void browserinitialization() {
		driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		}
	public void browserQuitAndClose()
	{
		//driver.close();
		driver.quit();
	}

	public static void main(String[] args) {
		Base obj = new Base();
		obj.browserinitialization();
		obj.browserQuitAndClose();
		// TODO Auto-generated method stub

	}

}

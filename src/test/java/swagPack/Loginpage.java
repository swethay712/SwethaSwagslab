package swagPack;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class Loginpage {
	public static WebDriver driver;
	@BeforeSuite
	public void OpenURL() throws InterruptedException {
		driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Thread.sleep(5000);
	}
	 @Test(priority=1)
	    public void loginTest() throws InterruptedException {
		 driver.findElement(By.id("user-name")).sendKeys("standard_user");
		 driver.findElement(By.id("password")).sendKeys("secret_sauce");
		 driver.findElement(By.id("login-button")).click();
		 Thread.sleep(5000);
	 }
	  @Test(priority = 2)
	    public void ItemsBelow10Dollars() throws InterruptedException, IOException {
	        // getting all items
	        List<WebElement> items = driver.findElements(By.className("inventory_item"));

	        for (WebElement item : items) {
	            String priceText = item.findElement(By.className("inventory_item_price")).getText().replace("$", "");
	            double price = Double.parseDouble(priceText);
	            if (price < 10.0) {
	                String itemName = item.findElement(By.className("inventory_item_name")).getText();
	                item.findElement(By.tagName("button")).click();
	                System.out.println("Added to cart: " + itemName + " | Price: $" + price);
	            }
	        }
	        driver.findElement(By.id("shopping_cart_container")).click();
	        Thread.sleep(2000);
	        driver.findElement(By.id("checkout")).click();
	        Thread.sleep(1000);
	        driver.findElement(By.id("first-name")).sendKeys("swetha");
	        driver.findElement(By.id("last-name")).sendKeys("Yalla");
	        driver.findElement(By.id("postal-code")).sendKeys("53349");
	        driver.findElement(By.id("continue")).click();
	        Thread.sleep(1000);
	        driver.findElement(By.id("finish")).click();
	        Thread.sleep(2000);
	        WebElement TQMsg = driver.findElement(By.className("complete-header"));
	        Thread.sleep(2000);
	        TakesScreenshot ts = (TakesScreenshot) driver;
	        File src = ts.getScreenshotAs(OutputType.FILE);
	        String  dest = System.getProperty("user.dir") + "\\screenshot\\"+"image.png";
	       
	        FileUtils.copyFile(src,new File(dest));

	    }
	 
	@AfterSuite
	public void closeURL() {
		driver.close();
		
	}
	

}

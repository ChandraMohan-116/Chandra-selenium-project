package sql.Db;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
 
public class LoginAutomation {
    public static void main(String[] args) throws InterruptedException {
        // Set ChromeDriver path
    	System.setProperty("webdriver.chrome.driver", "D:\\selenium Testing\\chromedriver-win64\\chromedriver.exe");

        // Open Chrome
        WebDriver driver = new ChromeDriver();
 
        // Go to login page
        driver.get("https://practicetestautomation.com/practice-test-login/");
 
        // Locate fields and login button
        WebElement uname = driver.findElement(By.id("username"));
        WebElement pwd = driver.findElement(By.id("password"));
        WebElement loginBtn = driver.findElement(By.id("submit")); // locator for practice site
 
        // Enter credentials
        uname.sendKeys("student");
        pwd.sendKeys("Password123");
        loginBtn.click();
 
        // Wait for 2 seconds
        Thread.sleep(2000);
 
        // Print result
        System.out.println("Login test done for student");
 
        // Close browser
        driver.quit();
    }
}
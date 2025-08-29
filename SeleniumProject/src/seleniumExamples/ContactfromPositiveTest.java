package seleniumExamples;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ContactfromPositiveTest {

    public static void main(String[] args) {
        // Your ChromeDriver path
        System.setProperty("webdriver.chrome.driver", "D:\\selenium Testing\\chromedriver-win64\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            driver.get("https://www.mycontactform.com/samples/rental.php");

            WebElement dropDown = driver.findElement(By.name("q[22]"));
            Select options = new Select(dropDown);
            options.selectByIndex(1);

            driver.findElement(By.id("q[1]")).sendKeys("Chandra");                 
            driver.findElement(By.id("q[2]")).sendKeys("chandu");                    
            driver.findElement(By.id("email")).sendKeys("chandra@gmail.com");    
            driver.findElement(By.id("q[3]")).sendKeys("9876543210");              

            driver.findElement(By.xpath("//input[@name='q[4]' and @value='Phone']")).click();
            driver.findElement(By.xpath("//input[@name='q[5]' and @value='Morning']")).click();

            new Select(driver.findElement(By.id("q[6]"))).selectByIndex(2);
            new Select(driver.findElement(By.id("q[19]"))).selectByIndex(2);
            new Select(driver.findElement(By.id("q[20]"))).selectByIndex(2);
            new Select(driver.findElement(By.id("q[7]"))).selectByIndex(2);
            new Select(driver.findElement(By.id("q[8]"))).selectByIndex(2);
            new Select(driver.findElement(By.name("q[9]"))).selectByIndex(2);
            new Select(driver.findElement(By.name("q[10]"))).selectByIndex(2);

            driver.findElement(By.id("q[11]")).sendKeys("London");

            new Select(driver.findElement(By.name("q[12]"))).selectByIndex(2);
            new Select(driver.findElement(By.name("q[16]"))).selectByIndex(2);
            new Select(driver.findElement(By.name("q[13]"))).selectByIndex(3);
            new Select(driver.findElement(By.name("q[17]"))).selectByIndex(2);
            new Select(driver.findElement(By.name("q[14]"))).selectByIndex(1);

            driver.findElement(By.xpath("//input[@name='q[15]' and @value='No']")).click();
            driver.findElement(By.name("q[21]")).sendKeys("Learning selenium");

            driver.findElement(By.name("submit")).click();
            System.out.println("Rental details updated successfully");
        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}

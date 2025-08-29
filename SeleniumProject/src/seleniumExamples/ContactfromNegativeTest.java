package seleniumExamples;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;

public class ContactfromNegativeTest {

    public static void main(String[] args) {
        // Set the path to your ChromeDriver executable
        String chromeDriverPath = "D:\\selenium Testing\\chromedriver-win64\\chromedriver.exe";

        // Optional: Check if the ChromeDriver file exists
        File file = new File(chromeDriverPath);
        if (!file.exists()) {
            System.out.println("ChromeDriver not found at: " + chromeDriverPath);
            return; // Exit the program if the driver is not found
        }

        // Set the system property for ChromeDriver
        System.setProperty("webdriver.chrome.driver", chromeDriverPath);

        // Initialize the WebDriver
        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            // Open the sample rental form without entering any data
            driver.get("https://www.mycontactform.com/samples/rental.php");

            // Click the submit button without filling required fields
            driver.findElement(By.name("submit")).click();

            // Capture and print the body text (which includes error messages)
            WebElement error = driver.findElement(By.tagName("body"));
            System.out.println("Error message:");
            System.out.println(error.getText());

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Close the browser
            driver.quit();
        }
    }
}


 

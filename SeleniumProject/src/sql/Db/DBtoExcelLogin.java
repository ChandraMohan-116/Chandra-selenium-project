package sql.Db;

import java.io.FileOutputStream;
import java.sql.*;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
 
public class DBtoExcelLogin {
    public static void main(String[] args) throws Exception {
        // DB Connection
        String url = "jdbc:mysql://localhost:3306/user_accounts";
        String uname = "root";     // your MySQL username
        String pass = "12345";      // your MySQL password
 
        Connection con = DriverManager.getConnection(url, uname, pass);
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM login_users");
 
        Workbook wb = new XSSFWorkbook();
        Sheet sheet = wb.createSheet("LoginResults");
 
        int rowNum = 0;
        Row header = sheet.createRow(rowNum++);
        header.createCell(0).setCellValue("Username");
        header.createCell(1).setCellValue("Password");
        header.createCell(2).setCellValue("Result");
 
        // Selenium setup - point to the chromedriver.exe
        System.setProperty("webdriver.chrome.driver", "D:\\selenium Testing\\chromedriver-win64\\chromedriver.exe");

 
        while (rs.next()) {
            String user = rs.getString("username");
            String pwd = rs.getString("password");
 
            WebDriver driver = new ChromeDriver();
            driver.get("https://practicetestautomation.com/practice-test-login/");
 
            driver.findElement(By.id("username")).sendKeys(user);
            driver.findElement(By.id("password")).sendKeys(pwd);
            driver.findElement(By.id("submit")).click();
 
            Thread.sleep(2000);
 
            String result = driver.getPageSource().contains("Logged In Successfully") ? "SUCCESS" : "FAIL";
 
            driver.quit();
 
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(user);
            row.createCell(1).setCellValue(pwd);
            row.createCell(2).setCellValue(result);
        }
 
        FileOutputStream fos = new FileOutputStream("LoginResults.xlsx");
        wb.write(fos);
        fos.close();
        wb.close();
 
        con.close();
        System.out.println("Test results saved to Excel.");
    }
}

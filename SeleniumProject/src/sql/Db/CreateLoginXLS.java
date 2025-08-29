package sql.Db;
import java.io.FileOutputStream;
import java.sql.*;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
 
public class CreateLoginXLS {
    public static void main(String[] args) throws Exception {
        // 1) DB connection (change password if needed)
        String url = "jdbc:mysql://localhost:3306/user_accounts";
        String user = "root";
        String pass = "12345";
 
        // 2) Query users
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection(url, user, pass);
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT username, password FROM login_users");
 
        // 3) Create workbook + sheet
        Workbook wb = new XSSFWorkbook();
        Sheet sheet = wb.createSheet("LoginUsers");
 
        // 4) Header
        int rowNum = 0;
        Row header = sheet.createRow(rowNum++);
        header.createCell(0).setCellValue("Username");
        header.createCell(1).setCellValue("Password");
 
        // 5) Rows
        while (rs.next()) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(rs.getString("username"));
            row.createCell(1).setCellValue(rs.getString("password"));
        }
 
        // 6) Save as LoginXLS.xlsx in project folder
        for (int c = 0; c < 2; c++) sheet.autoSizeColumn(c);
        try (FileOutputStream fos = new FileOutputStream("LoginXLS.xlsx")) {
            wb.write(fos);
        }
        wb.close();
        con.close();
 
        System.out.println("✅ Created LoginXLS.xlsx in your project folder.");
    }
}

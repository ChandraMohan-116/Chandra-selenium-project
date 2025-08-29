package sql.Db;


	import java.sql.Connection;

	import java.sql.DriverManager;

	import java.sql.PreparedStatement;
	 
	public class CreateUsersDB {

	    public static void main(String[] args) {

	        // 1) DB connection details – change if needed

	        String url = "jdbc:mysql://localhost:3306/user_accounts";

	        String uname = "root";

	        String pass = "12345";
	 
	        // 2) Test data

	        String[][] users = {

	            {"chandra", "pass1"}, {"mohan", "pass2"}, {"reddy", "pass3"},

	            {"rana", "pass4"}, {"chinni", "pass5"}, {"lokesh", "pass6"},

	            {"divya", "pass7"}, {"shanmukh", "pass8"}, {"sathi", "pass9"},

	            {"sai", "pass10"}

	        };
	 
	        try {

	            Class.forName("com.mysql.cj.jdbc.Driver");

	            try (Connection con = DriverManager.getConnection(url, uname, pass)) {

	                String sql = "INSERT INTO login_users(username, password) VALUES(?, ?)";

	                try (PreparedStatement ps = con.prepareStatement(sql)) {

	                    for (String[] u : users) {

	                        ps.setString(1, u[0]);

	                        ps.setString(2, u[1]);

	                        ps.executeUpdate();

	                    }

	                }

	                System.out.println("10 users inserted successfully!");

	            }

	        } catch (Exception e) {

	            e.printStackTrace();

	        }

	    }

	}
	 
	 



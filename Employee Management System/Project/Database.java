package Project;

import java.sql.PreparedStatement;
import java.sql.Statement;
import javax.swing.table.DefaultTableModel;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import org.sqlite.SQLiteDataSource;

public class Database {
//	declaring connection and datasource variables
	static Connection conn;
	static SQLiteDataSource ds;

//	initialize method to initialize the database with  EmployeeDatas table
	public static void dbInit() {
		ds = new SQLiteDataSource();

		try {
            ds = new SQLiteDataSource();
            ds.setUrl("jdbc:sqlite:EmployeeDB.db");
        } catch ( Exception e ) {
            e.printStackTrace();

            System.exit(0);
        }
        try (Connection conn = ds.getConnection();
             Statement stmt = conn.createStatement()) {
        	 // sql query to add EmployeeData table
        	 String query = "CREATE TABLE IF NOT EXISTS EmployeeData ( "
        	 				+ "Employee_id TEXT PRIMARY KEY ,"
        	 				+ "Employee_name TEXT,"
        	 				+ "department TEXT,"
        	 				+ "Employee_joinDate TEXT,"
        	 				+ "Employee_gender TEXT,"
        	 				+ "Employee_contact TEXT,"
        	 				+ "Employee_email TEXT,"
        	 				+ "salary TEXT,"
        	 				+ "Employee_address TEXT"
        	 				+ " );";

        	 // executing the query using statement variable
        	 stmt.executeUpdate(query);

        } catch ( SQLException e ) {
            e.printStackTrace();
            System.exit( 0 );
        }
    }

//	function to add the EmployeeData into the database
	protected static void insertEmployeeData(String id, String name, String department,
									 String joinDate, String gender, String contact, String salary, String email, String address
									) throws SQLException {
		String query = "INSERT INTO EmployeeData(Employee_id, Employee_name, department, Employee_joinDate, Employee_gender, Employee_contact, salary, Employee_email, Employee_address) VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?)";

		try (Connection conn = ds.getConnection();
		     PreparedStatement pstmt = conn.prepareStatement(query)) {
			pstmt.setString(1, id);
			pstmt.setString(2, name);
			pstmt.setString(3, department);
			pstmt.setString(4, joinDate);
			pstmt.setString(5, gender);
			pstmt.setString(6, contact);
			pstmt.setString(7, salary);
			pstmt.setString(8, email);
			pstmt.setString(9, address);
			pstmt.executeUpdate();
		}
	}

//	Function to update the EmployeeData data using the id
	protected static void updateEmployeeData(String id, String name, String department, String contact,
			 String joinDate, String gender, String email, String salary, String address
			) throws SQLException {
		String query = "UPDATE EmployeeData SET Employee_name = ?, department = ?, Employee_contact = ?, Employee_joinDate = ?, Employee_gender = ?, salary = ?, Employee_email = ?, Employee_address = ? WHERE Employee_id = ?";

		try (Connection conn = ds.getConnection();
		     PreparedStatement pstmt = conn.prepareStatement(query)) {
			pstmt.setString(1, name);
			pstmt.setString(2, department);
			pstmt.setString(3, contact);
			pstmt.setString(4, joinDate);
			pstmt.setString(5, gender);
			pstmt.setString(6, salary);
			pstmt.setString(7, email);
			pstmt.setString(8, address);
			pstmt.setString(9, id);
			pstmt.executeUpdate();
		}
	}

	//	function to delete the EmployeeData from the database
	protected static void deleteEmployeeData(String id) throws SQLException {
		String query = "DELETE FROM EmployeeData WHERE Employee_id = ?";

		try (Connection conn = ds.getConnection();
		     PreparedStatement pstmt = conn.prepareStatement(query)) {
			pstmt.setString(1, id);
			pstmt.executeUpdate();
		}
	}

	//	function that searches the EmployeeData in the database and updates the values using table model
	public static void searchEmployeeData(DefaultTableModel model, String searchTerm, String column) throws SQLException {
		model.setRowCount(0);
		String query = "SELECT * FROM EmployeeData WHERE " + column + " LIKE ?";

		try (Connection conn = ds.getConnection();
		     PreparedStatement pstmt = conn.prepareStatement(query)) {
			pstmt.setString(1, "%" + searchTerm + "%");
			try (ResultSet rs = pstmt.executeQuery()) {
				while (rs.next()) {
					String id = rs.getString("Employee_id");
					String name = rs.getString("Employee_name");
					String department = rs.getString("department");
					String joinDate = rs.getString("Employee_joinDate");
					String gender = rs.getString("Employee_gender");
					String contact = rs.getString("Employee_contact");
					String salary = rs.getString("salary");
					String email = rs.getString("Employee_email");
					String address = rs.getString("Employee_address");

					model.addRow(new Object[]{id, name, department, joinDate, gender, contact, salary, email, address});
				}
			}
		}
	}

	// function to fetch the data and add it to the model so that the jtable is updated
	public static void loadData(DefaultTableModel model) throws SQLException {
		model.setRowCount(0);
		String query = "SELECT * FROM EmployeeData";

		try (Connection conn = ds.getConnection();
		     Statement stmt = conn.createStatement();
		     ResultSet rs = stmt.executeQuery(query)) {

			while (rs.next()) {
				String id = rs.getString("Employee_id");
				String name = rs.getString("Employee_name");
				String department = rs.getString("department");
				String joinDate = rs.getString("Employee_joinDate");
				String gender = rs.getString("Employee_gender");
				String contact = rs.getString("Employee_contact");
				String salary = rs.getString("salary");
				String email = rs.getString("Employee_email");
				String address = rs.getString("Employee_address");

				model.addRow(new Object[]{id, name, department, joinDate, gender, contact, salary, email, address});
			}
		}
	}
}
	


package dbClasses;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class Database {

    private String url = "jdbc:mysql://138.49.184.206:3306/";	// URL for server
    private String dbName = "becker2280_GuitarShop";				// TODO: set to your dbName on the server
    //private String dbName = "zoellick9794_a4";
    private String username = "zoellick9794"; 						// TODO: your username on the server
    private String password; 									// your password on the server, set in constructor for privacy
    private Connection connection;								// connection object for running queries

    /**
     * Constructor for the dbClasses.Database class.
     * Set the password for the user in this function.
     */
    public Database() {
        password = "Rwz3tpYPRX8H8!v3"; //TODO: set this to your password
    }


    /**
     * Construct the url to connect to the database, and establish a connection.
     */
    public void connect() {
        try {
            url = url + dbName + "?";
            System.out.println(url);
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(url, username, password);
            System.out.println("Connection succesful");

        } catch (SQLException | ClassNotFoundException e) {
            System.out.println("Cannot connect!");
            System.out.println(e);
        }
    }

    /**
     * Closes the connection with the database.
     */
    public void disconnect() {
        try {
            connection.close();
            System.out.println("Disconnected");
        } catch (SQLException e) {
            System.out.println("Cannot disconnect!");
        }
    }

    public ArrayList<Employee> GetAboveAverageSalary() throws SQLException{
        ArrayList<Employee> emps = new ArrayList<>();

        String query = "SELECT Employee_ID, Employee_FName, Employee_LName, Employee_Salary, Location_ID FROM Employee WHERE Employee_Salary > (SELECT AVG(Employee_Salary) FROM Employee) ORDER BY Employee_Salary DESC";
        PreparedStatement stmt = connection.prepareStatement(query);

        ResultSet results = stmt.executeQuery();

        while(results.next()){
            Employee e = new Employee(
              results.getInt("Employee_ID"),
              results.getString("Employee_FName"),
                    results.getString("Employee_LName"),
                    results.getFloat("Employee_Salary"),
                    results.getInt("Location_ID")
            );
            emps.add(e);
        }
        return emps;
    }

    public ArrayList<SalaryLocation> GetTenHighestPaid() throws SQLException{
        ArrayList<SalaryLocation> salLocs = new ArrayList<>();

        String query = "SELECT Location_ID, MAX(Employee_Salary) AS Highest_Salary " +
                "FROM Employee " +
                "GROUP BY Location_ID " +
                "ORDER BY Highest_Salary DESC " +
                "LIMIT 10";
        PreparedStatement stmt = connection.prepareStatement(query);

        ResultSet results = stmt.executeQuery();

        while(results.next()){
            SalaryLocation salLoc = new SalaryLocation(
                    results.getInt("Location_ID"),
                    results.getFloat("Highest_Salary")
            );
            salLocs.add(salLoc);
        }



        return salLocs;
    }

    //simple get functions

    public Customer getCustomerByID(int id) throws SQLException {
        String query = "SELECT * FROM Customer WHERE Customer_ID = ?";
        PreparedStatement stmt = connection.prepareStatement(query);
        stmt.setInt(1, id);
        ResultSet results = stmt.executeQuery();
        Customer c = null;

        if(results.next()){
            int res_ID = results.getInt("Customer_ID");
            String res_FName = results.getString("Customer_Fname");
            String res_LName = results.getString("Customer_Lname");
            String res_address = results.getString("Customer_StreetAddress");

            c = new Customer(res_ID, res_FName, res_LName, res_address);
        }
        return c;
    }

    public ArrayList<Customer> getAllCustomers() throws SQLException {
        ArrayList<Customer> customers = new ArrayList<>();

        String query = "SELECT * FROM Customer";
        PreparedStatement stmt = connection.prepareStatement(query);
        ResultSet results = stmt.executeQuery();

        while (results.next()) {
            Customer customer = new Customer(
                    results.getInt("Customer_ID"),
                    results.getString("Customer_FName"),
                    results.getString("Customer_LName"),
                    results.getString("Customer_StreetAddress")
            );
            customers.add(customer);

        }
        return customers;
    }

    public ArrayList<Location> getAllLocations() throws SQLException {
        ArrayList<Location> locations = new ArrayList<>();

        String query = "SELECT * FROM Location";
        PreparedStatement stmt = connection.prepareStatement(query);
        ResultSet results = stmt.executeQuery();

        while (results.next()) {
            Location location = new Location(
                    results.getInt("Location_ID"),
                    results.getString("Location_StreetAddress")
            );
            locations.add(location);

        }
        return locations;
    }

    //todo: we need to handle managers
    public Location getLocationByID(int id) throws SQLException {
        String query = "SELECT * FROM Location WHERE Location_ID = ?";
        PreparedStatement stmt = connection.prepareStatement(query);
        stmt.setInt(1, id);
        ResultSet results = stmt.executeQuery();
        Location l = null;

        if(results.next()){
            int res_ID = results.getInt("Location_ID");
            String res_Address = results.getString("Location_StreetAddress");

            l = new Location(res_ID, res_Address);
        }
        return l;
    }

    public Employee getEmployeeByID(int id) throws SQLException {
        String query = "SELECT * FROM Employee WHERE Employee_ID = ?";
        PreparedStatement stmt = connection.prepareStatement(query);
        stmt.setInt(1, id);
        ResultSet results = stmt.executeQuery();
        Employee e = null;

        if(results.next()){
            int res_ID = results.getInt("Employee_ID");
            String res_FName = results.getString("Employee_Fname");
            String res_LName = results.getString("Employee_Lname");
            float res_Salary = results.getFloat("Employee_Salary");
            int res_Location_ID = results.getInt("Location_ID");

            e = new Employee(res_ID, res_FName, res_LName, res_Salary, res_Location_ID);
        }
        return e;
    }

	public ArrayList<Employee> getEmployeesByLocation(int locationID) throws SQLException {
		ArrayList<Employee> employees = new ArrayList<>();
		String query = "SELECT * FROM Employee WHERE Location_ID = ?";

		try (PreparedStatement stmt = connection.prepareStatement(query);) {
			stmt.setInt(1, locationID);

			try (ResultSet results = stmt.executeQuery()) {
				while (results.next()) {
					Employee employee = new Employee(
							results.getInt("Employee_ID"),
							results.getString("Employee_FName"),
							results.getString("employee_LName"),
							results.getFloat("Employee_Salary"),
							results.getInt("Location_ID")
					);
					employees.add(employee);
				}

			}
			return employees;
		}
	}

	public ArrayList<Object[]> getTop10Guitars() throws SQLException {
		ArrayList<Object[]> guitars = new ArrayList<>();

		String query = """
			SELECT Model_Brand, Model_Name, Guitar_Price
			FROM (
				SELECT Model_Brand, Model_Name, Guitar_Price
				FROM Guitar
				JOIN Model ON Guitar.ModelID = Model.ModelID
				ORDER BY Guitar_Price DESC, Guitar_ID
				LIMIT 10
			) AS TopGuitars
			ORDER BY Model_Brand, Guitar_Price DESC
			""";

		try (PreparedStatement stmt = connection.prepareStatement(query);) {
			ResultSet results = stmt.executeQuery();

			while (results.next()) {
				guitars.add(new Object[]{
						results.getString("Model_Brand"),
						results.getString("Model_Name"),
						results.getString("Guitar_Price")
				});
			}
		}

		return guitars;
	}

	public ArrayList<Object[]> getLocationsOverFiveEmployees() throws SQLException {
		ArrayList<Object[]> locations = new ArrayList<>();

		String query = """
            SELECT Location.Location_ID, Location_StreetAddress,
                   COUNT(Employee_ID) AS Employee_Count
            FROM Location
            JOIN Employee ON Location.Location_ID = Employee.Location_ID
            GROUP BY Location.Location_ID, Location_StreetAddress
            HAVING COUNT(Employee_ID) > 5
            """;

		try (PreparedStatement stmt = connection.prepareStatement(query);
			ResultSet results = stmt.executeQuery()) {

			while (results.next()) {
				locations.add(new Object[]{
						results.getInt("Location_ID"),
						results.getString("Location_StreetAddress"),
						results.getInt("Employee_Count")
				});
			}
		}
		return locations;
	}

    public void addGuitar(Guitar guitar) throws SQLException{
        String query = "INSERT INTO Guitar " +
                "(Guitar_Price, Guitar_Condition, Guitar_Status, ModelID, Location_ID)" +
                "VALUES (?, ?, ?, ?, ?)";
        try(PreparedStatement stmt = connection.prepareStatement(query)){
            stmt.setFloat(1, guitar.getGuitar_Price());
            stmt.setString(2, guitar.getGuitar_Condition());
            stmt.setString(3, guitar.getGuitar_Status());
            stmt.setInt(4, guitar.getModelID());
            stmt.setInt(5, guitar.getLocation_ID());

            stmt.executeUpdate();
        }
    }

    public void deleteEmployee(Employee employee) throws SQLException{
        String query = "DELETE FROM Employee WHERE Employee_ID = ?";

        try(PreparedStatement stmt = connection.prepareStatement(query)){
            stmt.setInt(1, employee.getEmployee_ID());
            stmt.executeUpdate();
        }
    }

	public void addEmployee(Employee employee) throws SQLException {
		String query = "INSERT INTO Employee " +
				"(Employee_FName, Employee_LName, Employee_Salary, Location_ID) " +
				"VALUES (?, ?, ?, ?)";

		try (PreparedStatement stmt = connection.prepareStatement(query)) {

			stmt.setString(1, employee.getEmployee_FName());
			stmt.setString(2, employee.getEmployee_LName());
			stmt.setFloat(3, employee.getEmployee_Salary());
			stmt.setInt(4, employee.getLocation_ID());

			stmt.executeUpdate();
		}
	}

	public void updateEmployee(Employee employee) throws SQLException {
		String query = "UPDATE Employee SET "
				+ "Employee_FName = ?, Employee_LName = ?, " +
				"Employee_Salary = ?, Location_ID = ? " +
				"WHERE Employee_ID = ?";

		try (PreparedStatement stmt = connection.prepareStatement(query)) {

			stmt.setString(1, employee.getEmployee_FName());
			stmt.setString(2, employee.getEmployee_LName());
			stmt.setFloat(3, employee.getEmployee_Salary());
			stmt.setInt(4, employee.getLocation_ID());
			stmt.setInt(5, employee.getEmployee_ID());

			stmt.executeUpdate();
		}
	}
}

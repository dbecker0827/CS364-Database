package GuiStuff;

import dbClasses.*;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.ArrayList;
import java.sql.SQLException;

public class GUI extends JFrame {
	private Database db;

	public GUI(Database db) {
		this.db = db;
		setTitle("Guitar Store Management");
		setSize(800, 600);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);

		//sets up the home page

		JPanel locationPanel = new JPanel();

		locationPanel.setLayout(new GridLayout(0, 3, 15, 15));

		locationPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

		//for each location, make a location card button

		ArrayList<Location> locations = null;
		try {
			locations = db.getAllLocations();

			for (Location l : locations) {
				LocationCard card = new LocationCard(l);

				//handle showing employee information when a location card is clicked.
				card.addActionListener(e -> showEmployees(l));

				locationPanel.add(card);
			}

			add(new JScrollPane(locationPanel));


		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

		JPanel buttonPanel = new JPanel();

		JButton top10Button = new JButton("Top 10 Most Expensive Guitars");
		top10Button.addActionListener(e -> showTop10Guitars());

		buttonPanel.add(top10Button);

		buttonPanel.add(top10Button);

		JButton highestPaid = new JButton("Top 10 Highest Paid Employees by Location");
		highestPaid.addActionListener(e -> showTop10HighestPaid());

		buttonPanel.add(highestPaid);

		JButton higherThanAverage = new JButton("Employees with higher than average salary");
		higherThanAverage.addActionListener(e -> showHigherThanAverageSalary());

		buttonPanel.add(higherThanAverage);

		JButton locationButton = new JButton("Location With Over 5 Employees");
		locationButton.addActionListener(e -> showLocationsOverFiveEmployees());

		buttonPanel.add(locationButton);

		add(buttonPanel, BorderLayout.SOUTH);

		setVisible(true);
	}

	private void showHigherThanAverageSalary(){
		try{
			ArrayList<Employee> employees = db.GetAboveAverageSalary();
			String[] columns = {"ID", "First Name", "Last Name", "Salary"};

			Object[][] data = new Object[employees.size()][4];

			for (int i = 0; i < employees.size(); i++) {
				Employee emp = employees.get(i);

				data[i][0] = emp.getEmployee_ID();
				data[i][1] = emp.getEmployee_FName();
				data[i][2] = emp.getEmployee_LName();
				data[i][3] = emp.getEmployee_Salary();
			}

			JTable table = new JTable(data, columns);
			table.setDefaultEditor(Object.class, null);
			table.setRowSelectionAllowed(true);
			table.setColumnSelectionAllowed(false);
			table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

			JOptionPane.showMessageDialog(
					this,
					new JScrollPane(table),
					"Employees who make above average salary",
					JOptionPane.PLAIN_MESSAGE);
		}catch (Exception e){
			System.out.println(e.getMessage());
		}

	}

	private void showTop10HighestPaid(){
		try {
			ArrayList<SalaryLocation> highestPaid = db.GetTenHighestPaid();

			String[] columns = {"Location ID", "Highest Salary"};


			Object[][] data = new Object[highestPaid.size()][columns.length];

			for (int i = 0; i < highestPaid.size(); i++) {
				SalaryLocation location = highestPaid.get(i);

				data[i][0] = location.getLoc();
				data[i][1] = location.getSal();
			}

			JTable table = new JTable(data, columns);
			table.setDefaultEditor(Object.class, null);

			JOptionPane.showMessageDialog(
					this,
					new JScrollPane(table),
					"Top 10 Highest paid by Location",
					JOptionPane.PLAIN_MESSAGE);

		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, e.getMessage());
		}
	}

	private void showTop10Guitars() {
		try {
			ArrayList<Object[]> guitars = db.getTop10Guitars();

			String[] columns = {"Brand", "Model", "Price"};

			Object[][] data = guitars.toArray(new Object[0][]);

			JTable table = new JTable(data, columns);
			table.setDefaultEditor(Object.class, null);

			JOptionPane.showMessageDialog(
					this,
					new JScrollPane(table),
					"Top 10 Most Expensive Guitars",
					JOptionPane.PLAIN_MESSAGE);

		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, e.getMessage());
		}
	}

	private void showLocationsOverFiveEmployees() {
		try {
			ArrayList<Object[]> locations = db.getLocationsOverFiveEmployees();

			String[] coloumns = {"Location ID", "Street Address", "Employee Count" };

			Object[][] data = locations.toArray(new Object[0][]);

			JTable table = new JTable(data, coloumns);
			table.setDefaultEditor(Object.class, null);

			JOptionPane.showMessageDialog(
					this,
					new JScrollPane(table),
					"Locations With Over 5 Employees",
					JOptionPane.PLAIN_MESSAGE);
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, e.getMessage());
		}
	}

	//displays a table with selectable rows, one for each employee in a given location
	private void showEmployees(Location location) {
		try {
			ArrayList<Employee> employees = db.getEmployeesByLocation(location.getLocation_ID());

			String[] columns = {"ID", "First Name", "Last Name", "Salary"};

			Object[][] data = new Object[employees.size()][4];

			for (int i = 0; i < employees.size(); i++) {
				Employee emp = employees.get(i);

				data[i][0] = emp.getEmployee_ID();
				data[i][1] = emp.getEmployee_FName();
				data[i][2] = emp.getEmployee_LName();
				data[i][3] = emp.getEmployee_Salary();
			}

			JTable table = new JTable(data, columns);
			table.setDefaultEditor(Object.class, null);
			table.setRowSelectionAllowed(true);
			table.setColumnSelectionAllowed(false);
			table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

			String[] options = {"Add Employee", "Edit Employee", "Delete Employee", "Add Guitar", "Close"};

			int choice = JOptionPane.showOptionDialog(
					this,
					new JScrollPane(table),
					location.getLocation_StreetAddress(),
					JOptionPane.DEFAULT_OPTION,
					JOptionPane.PLAIN_MESSAGE,
					null, options, options[0]);

			if (choice == 0) {
				addEmployee(location);
			} else if (choice == 1) {
				int selectedRow = table.getSelectedRow();

				//this means there was no employee selected but the user still pressed edit or delete
				if (selectedRow == -1) {
					JOptionPane.showMessageDialog(this, "Please select an employee");
					return;
				}

				Employee employee = employees.get(selectedRow);
				editEmployee(employee);
			} else if(choice == 2){
				int selectedRow = table.getSelectedRow();

				//this means there was no employee selected but the user still pressed edit or delete
				if (selectedRow == -1) {
					JOptionPane.showMessageDialog(this, "Please select an employee");
					return;
				}

				Employee e = employees.get(selectedRow);
				deleteEmployee(e);
			} else if(choice == 3){
				addGuitar(location);

			}

		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, e.getMessage());
		}
	}

	private void addGuitar(Location location){

		//Text fields for the needed fields, location is implied.
		JTextField GuitarPrice = new JTextField();
		JTextField GuitarCondition = new JTextField();
		JTextField GuitarStatus = new JTextField();
		JTextField GuitarModelID = new JTextField();

		JPanel panel = new JPanel(new GridLayout(0, 2));

		panel.add(new JLabel("Guitar Price"));
		panel.add(GuitarPrice);

		panel.add(new JLabel("Guitar Condition"));
		panel.add(GuitarCondition);

		panel.add(new JLabel("Guitar Status"));
		panel.add(GuitarStatus);

		panel.add(new JLabel("Guitar ModelID"));
		panel.add(GuitarModelID);

		int result = JOptionPane.showConfirmDialog(
				this,
				panel,
				"Add Guitar",
				JOptionPane.OK_CANCEL_OPTION);

		//create the actual guitar object without ID, then add it to the db
		if(result == JOptionPane.OK_OPTION){
			try{
				float price = Float.parseFloat(GuitarPrice.getText());
				String condition = GuitarCondition.getText();
				String status = GuitarStatus.getText();
				int model = Integer.parseInt(GuitarModelID.getText());
				int loc = location.getLocation_ID();
				Guitar guitar = new Guitar(price, condition, status, model, loc);

				db.addGuitar(guitar);

				JOptionPane.showMessageDialog(this, "Guitar Added Successfully");


			}catch(Exception e){
				System.out.println(e.getMessage());
			}
		}

	}

	private void addEmployee(Location location) {
		JTextField firstName = new JTextField();
		JTextField lastName = new JTextField();
		JTextField salary = new JTextField();

		JPanel panel = new JPanel(new GridLayout(0, 2));

		panel.add(new JLabel("First Name"));
		panel.add(firstName);

		panel.add(new JLabel("Last Name"));
		panel.add(lastName);

		panel.add(new JLabel("Salary"));
		panel.add(salary);

		int result = JOptionPane.showConfirmDialog(
				this,
				panel,
				"add Employee",
				JOptionPane.OK_CANCEL_OPTION);

		if (result == JOptionPane.OK_OPTION) {
			try {
				String fName = firstName.getText().trim();
				String lName = lastName.getText().trim();
				float pay = Float.parseFloat(salary.getText());

				if (fName.isEmpty() || lName.isEmpty() || pay < 0) {
					JOptionPane.showMessageDialog(this, "Invalid employee Info");
					return;
				}

				Employee employee = new Employee(fName, lName, pay, location.getLocation_ID());

				db.addEmployee(employee);

				JOptionPane.showMessageDialog(this, "Employee Added Successfully");


			} catch (NumberFormatException e) {

				JOptionPane.showMessageDialog(this, "Invalid employee Info");

			} catch (SQLException e) {
				JOptionPane.showMessageDialog(this, e.getMessage());
			}
		}
	}

	private void deleteEmployee(Employee employee){
		int id = employee.getEmployee_ID();
		System.out.println(id);

		try {
			db.deleteEmployee(employee);
		}catch (Exception e){
			System.out.println(e.toString());
			JOptionPane.showMessageDialog(this, "You cannot delete this employee due to a foreign key constraint.");
		}
		//delete the employee from the db
		//handle updating the list that is displayed.

	}

	private void editEmployee(Employee employee) {
		JTextField firstName = new JTextField(employee.getEmployee_FName());
		JTextField lastName = new JTextField(employee.getEmployee_LName());
		JTextField salary = new JTextField(String.valueOf(employee.getEmployee_Salary()));

		JPanel panel = new JPanel(new GridLayout(0, 2));

		panel.add(new JLabel("First Name"));
		panel.add(firstName);

		panel.add(new JLabel("Last Name"));
		panel.add(lastName);

		panel.add(new JLabel("Salary"));
		panel.add(salary);

		int result = JOptionPane.showConfirmDialog(this, panel, "Edit Employee", JOptionPane.OK_CANCEL_OPTION);

		if (result == JOptionPane.OK_OPTION) {
			try {
				String fName = firstName.getText().trim();
				String lName = lastName.getText().trim();
				float pay = Float.parseFloat(salary.getText());

				if (fName.isEmpty() || lName.isEmpty() || pay < 0) {
					JOptionPane.showMessageDialog(this, "Invalid employee Info");
					return;
				}

				employee.setEmployee_FName(fName);
				employee.setEmployee_LName(lName);
				employee.setEmployee_Salary(pay);

				db.updateEmployee(employee);

				JOptionPane.showMessageDialog(this, "Employee Edited Successfully");

			}

			catch (NumberFormatException e) {
				JOptionPane.showMessageDialog(this, "Invalid employee Info");
			} catch (SQLException e) {
				JOptionPane.showMessageDialog(this, e.getMessage());
			}
		}
	}
}
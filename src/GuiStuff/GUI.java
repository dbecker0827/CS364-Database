package GuiStuff;

import dbClasses.Location;
import dbClasses.Database;
import dbClasses.Employee;

import javax.swing.*;
import java.awt.*;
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

        JPanel locationPanel = new JPanel();

        locationPanel.setLayout(new GridLayout(0,3,15,15));

        locationPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        ArrayList<Location> locations = null;
        try{
            locations = db.getAllLocations();

            for(Location l : locations){
                LocationCard card = new LocationCard(l);

				card.addActionListener(e -> showEmployees(l));

                locationPanel.add(card);
            }

            add(new JScrollPane(locationPanel));



        }catch(Exception e){
            System.out.println(e.getMessage());
        }





        setVisible(true);
    }

	private void showEmployees(Location location) {
		try {
			ArrayList<Employee> employees = db.getEmployeesByLocation(location.getLocation_ID());

			StringBuilder message = new StringBuilder();

			for (Employee emp : employees){
				message.append(emp.getEmployee_FName())
						.append("")
						.append(emp.getEmployee_LName())
						.append("\n");
			}

			JOptionPane.showMessageDialog(this, message.toString());

		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, e.getMessage());
		}
	}
}
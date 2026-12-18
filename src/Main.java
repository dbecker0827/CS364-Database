import GuiStuff.GUI;
import dbClasses.Customer;
import dbClasses.Database;
import dbClasses.Location;

import javax.swing.*;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        //System.out.println("Hello, World!");
        Database db = new Database();
        db.connect();
        //System.out.println("Attempting to get a customer\n");


        ArrayList<Customer> Customers = new ArrayList<>();
        ArrayList<Location> Locations = new ArrayList<>();



        try{

            Customers = db.getAllCustomers();
            //System.out.println(Customers.size());
            Locations = db.getAllLocations();
            //System.out.println(Locations.size());
        } catch(Exception e){
            System.out.println(e.getMessage());
        }



        SwingUtilities.invokeLater(() -> new GUI(db));
        //db.disconnect();


    }
}
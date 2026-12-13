package GuiStuff;

import dbClasses.Location;
import dbClasses.Database;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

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
                locationPanel.add(card);
            }

            add(new JScrollPane(locationPanel));



        }catch(Exception e){
            System.out.println(e.getMessage());
        }



        setVisible(true);
    }
}
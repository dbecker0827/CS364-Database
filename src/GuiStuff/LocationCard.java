package GuiStuff;


import dbClasses.Location;

import javax.swing.*;
import java.awt.*;

//location cards are buttons used as the main way of interacting with the locations dashboard.
public class LocationCard extends JButton {
    private Location location;

    public LocationCard(Location location){
        this.location = location;

        setText(location.getLocation_StreetAddress());
        setPreferredSize(new Dimension(200,150));

        setFont(new Font("Ariel", Font.BOLD, 18));
        setBackground(Color.WHITE);
        setForeground(Color.BLACK);

        setFocusPainted(false);
        setCursor(new Cursor(Cursor.HAND_CURSOR));

        setBorder(BorderFactory.createLineBorder(
                Color.LIGHT_GRAY, 2
        ));

        //click event handler
        addActionListener(e -> {
            System.out.println(location.getLocation_StreetAddress());
        });
    }
}

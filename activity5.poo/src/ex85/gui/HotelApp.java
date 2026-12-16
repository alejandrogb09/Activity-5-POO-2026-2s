package ex85.gui;

import ex85.logic.Hotel;
import javax.swing.SwingUtilities;

public class HotelApp {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Hotel hotel = new Hotel();
            new HotelMainWindow(hotel).setVisible(true);
        });
    }
}
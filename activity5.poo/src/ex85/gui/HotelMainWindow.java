package ex85.gui;

import ex85.logic.Hotel;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;

public class HotelMainWindow extends JFrame {

    private final Hotel hotel;

    public HotelMainWindow(Hotel hotel) {
        super("Hotel");
        this.hotel = hotel;

        setSize(320, 380);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Menu");

        JMenuItem checkRoomsItem = new JMenuItem("Check rooms");
        JMenuItem checkOutItem = new JMenuItem("Guest check-out");

        checkRoomsItem.addActionListener(e -> new RoomsWindow(hotel).setVisible(true));
        checkOutItem.addActionListener(e -> promptCheckOut());

        menu.add(checkRoomsItem);
        menu.add(checkOutItem);
        menuBar.add(menu);
        setJMenuBar(menuBar);
    }

    private void promptCheckOut() {
        String input = JOptionPane.showInputDialog(
                this,
                "Enter room number (1-10):",
                "Guest Check-Out",
                JOptionPane.QUESTION_MESSAGE
        );

        if (input == null) {
            return;
        }

        try {
            int roomNumber = Integer.parseInt(input.trim());
            if (roomNumber < 1 || roomNumber > Hotel.TOTAL_ROOMS) {
                JOptionPane.showMessageDialog(
                        this,
                        "Room number must be between 1 and 10.",
                        "Invalid Room",
                        JOptionPane.INFORMATION_MESSAGE
                );
                return;
            }

            if (!hotel.isRoomOccupied(roomNumber)) {
                JOptionPane.showMessageDialog(
                        this,
                        "The selected room is not occupied.",
                        "Room Available",
                        JOptionPane.INFORMATION_MESSAGE
                );
                return;
            }

            new CheckOutWindow(hotel, roomNumber).setVisible(true);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Null field or invalid number format.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
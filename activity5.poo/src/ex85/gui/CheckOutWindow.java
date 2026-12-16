package ex85.gui;

import ex85.logic.Hotel;
import ex85.logic.Room;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class CheckOutWindow extends JFrame {

    private final Hotel hotel;
    private final int roomNumber;
    private final Room occupiedRoom;

    private JTextField checkOutDateField;
    private JButton calculateButton;
    private JButton registerCheckOutButton;
    private JLabel stayDaysLabel;
    private JLabel totalPaymentLabel;

    public CheckOutWindow(Hotel hotel, int roomNumber) {
        super("Guest Check-Out");
        this.hotel = hotel;
        this.roomNumber = roomNumber;
        this.occupiedRoom = hotel.getRoomByNumber(roomNumber);

        initComponents();
        setSize(340, 290);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    private void initComponents() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(4, 6, 4, 6);
        gbc.gridx = 0;

        gbc.gridy = 0;
        add(new JLabel("Room: " + roomNumber), gbc);

        String formattedCheckIn = hotel.getCheckInDateFormatted(roomNumber);
        gbc.gridy = 1;
        add(new JLabel("Check-in date: " + formattedCheckIn), gbc);

        gbc.gridy = 2;
        add(new JLabel("Check-out date (yyyy-MM-dd):"), gbc);

        checkOutDateField = new JTextField(16);
        gbc.gridy = 3;
        add(checkOutDateField, gbc);

        calculateButton = new JButton("Calculate");
        gbc.gridy = 4;
        add(calculateButton, gbc);

        stayDaysLabel = new JLabel("Stay days: ");
        gbc.gridy = 5;
        add(stayDaysLabel, gbc);

        totalPaymentLabel = new JLabel("Total: $");
        gbc.gridy = 6;
        add(totalPaymentLabel, gbc);

        registerCheckOutButton = new JButton("Register check-out");
        registerCheckOutButton.setEnabled(false);
        gbc.gridy = 7;
        add(registerCheckOutButton, gbc);

        calculateButton.addActionListener(e -> calculateStayAndTotal());
        registerCheckOutButton.addActionListener(e -> confirmCheckOut());
    }

    private void calculateStayAndTotal() {
        if (occupiedRoom == null || occupiedRoom.getGuest() == null) {
            JOptionPane.showMessageDialog(this, "No active guest found for this room.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String checkOutText = checkOutDateField.getText().trim();
        try {
            SimpleDateFormat parser = new SimpleDateFormat("yyyy-MM-dd");
            parser.setLenient(false);
            Date checkOutDate = parser.parse(checkOutText);
            Date checkInDate = occupiedRoom.getGuest().getCheckInDate();

            if (!checkOutDate.after(checkInDate)) {
                registerCheckOutButton.setEnabled(false);
                JOptionPane.showMessageDialog(
                        this,
                        "Check-out date must be greater than check-in date.",
                        "Invalid Date",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            occupiedRoom.getGuest().setCheckOutDate(checkOutDate);
            int days = occupiedRoom.getGuest().getStayDays();
            double total = days * occupiedRoom.getDailyRate();

            stayDaysLabel.setText("Stay days: " + days);
            totalPaymentLabel.setText("Total: $" + String.format("%.2f", total));
            registerCheckOutButton.setEnabled(true);
        } catch (ParseException ex) {
            registerCheckOutButton.setEnabled(false);
            JOptionPane.showMessageDialog(
                    this,
                    "Invalid date format. Use yyyy-MM-dd.",
                    "Date Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void confirmCheckOut() {
        hotel.checkOutGuest(roomNumber);
        JOptionPane.showMessageDialog(
                this,
                "Guest check-out registered. Room " + roomNumber + " is now available.",
                "Check-Out Complete",
                JOptionPane.INFORMATION_MESSAGE
        );
        dispose();
    }
}
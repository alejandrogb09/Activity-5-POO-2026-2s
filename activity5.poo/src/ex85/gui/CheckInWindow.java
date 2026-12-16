package ex85.gui;

import ex85.logic.Guest;
import ex85.logic.Hotel;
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

public class CheckInWindow extends JFrame {

    private final Hotel hotel;
    private final int reservedRoomNumber;
    private final Runnable onStateChanged;

    private JTextField checkInDateField;
    private JTextField firstNameField;
    private JTextField lastNameField;
    private JTextField idNumberField;
    private JButton acceptButton;
    private JButton cancelButton;

    public CheckInWindow(Hotel hotel, int reservedRoomNumber, Runnable onStateChanged) {
        super("Guest Check-In");
        this.hotel = hotel;
        this.reservedRoomNumber = reservedRoomNumber;
        this.onStateChanged = onStateChanged;

        initComponents();
        setSize(340, 260);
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
        gbc.gridwidth = 2;
        add(new JLabel("Room: " + reservedRoomNumber), gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(new JLabel("Check-in date (yyyy-MM-dd):"), gbc);

        checkInDateField = new JTextField(14);
        gbc.gridx = 1;
        gbc.gridy = 1;
        add(checkInDateField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        add(new JLabel("Guest Information"), gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = 3;
        add(new JLabel("First name:"), gbc);

        firstNameField = new JTextField(14);
        gbc.gridx = 1;
        gbc.gridy = 3;
        add(firstNameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        add(new JLabel("Last name:"), gbc);

        lastNameField = new JTextField(14);
        gbc.gridx = 1;
        gbc.gridy = 4;
        add(lastNameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 5;
        add(new JLabel("ID number:"), gbc);

        idNumberField = new JTextField(14);
        gbc.gridx = 1;
        gbc.gridy = 5;
        add(idNumberField, gbc);

        acceptButton = new JButton("Accept");
        gbc.gridx = 0;
        gbc.gridy = 6;
        add(acceptButton, gbc);

        cancelButton = new JButton("Cancel");
        gbc.gridx = 1;
        gbc.gridy = 6;
        add(cancelButton, gbc);

        acceptButton.addActionListener(e -> registerGuest());
        cancelButton.addActionListener(e -> dispose());
    }

    private void registerGuest() {
        String dateText = checkInDateField.getText().trim();
        String firstName = firstNameField.getText().trim();
        String lastName = lastNameField.getText().trim();
        String idText = idNumberField.getText().trim();

        if (dateText.isEmpty() || firstName.isEmpty() || lastName.isEmpty() || idText.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "All guest fields are mandatory.",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        try {
            SimpleDateFormat parser = new SimpleDateFormat("yyyy-MM-dd");
            parser.setLenient(false);
            Date checkInDate = parser.parse(dateText);
            int idNumber = Integer.parseInt(idText);

            Guest guest = new Guest(firstName, lastName, idNumber);
            hotel.checkInGuest(reservedRoomNumber, guest, checkInDate);

            if (onStateChanged != null) {
                onStateChanged.run();
            }

            JOptionPane.showMessageDialog(
                    this,
                    "Guest has been registered successfully.",
                    "Confirmation",
                    JOptionPane.INFORMATION_MESSAGE
            );
            dispose();
        } catch (ParseException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Invalid date format. Use yyyy-MM-dd.",
                    "Date Error",
                    JOptionPane.ERROR_MESSAGE
            );
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "ID number must be a valid integer.",
                    "Format Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
package ex85.gui;

import ex85.logic.Hotel;
import ex85.logic.Room;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;

public class RoomsWindow extends JFrame {

    private final Hotel hotel;
    private final JLabel[] statusLabels;
    private final JSpinner roomSpinner;

    public RoomsWindow(Hotel hotel) {
        super("Hotel Rooms");
        this.hotel = hotel;
        this.statusLabels = new JLabel[Hotel.TOTAL_ROOMS];
        this.roomSpinner = new JSpinner(new SpinnerNumberModel(1, 1, Hotel.TOTAL_ROOMS, 1));

        initComponents();
        refreshAvailability();
        setSize(760, 270);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));

        JPanel roomsGrid = new JPanel(new GridLayout(2, 5, 10, 10));
        roomsGrid.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));

        for (int i = 0; i < Hotel.TOTAL_ROOMS; i++) {
            Room room = hotel.getRooms().get(i);
            JPanel card = new JPanel(new GridLayout(3, 1));
            card.setBorder(BorderFactory.createLineBorder(java.awt.Color.LIGHT_GRAY));

            JLabel titleLabel = new JLabel("Room " + room.getRoomNumber(), JLabel.CENTER);
            titleLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));

            JLabel rateLabel = new JLabel("$" + (int) room.getDailyRate() + "/day", JLabel.CENTER);
            rateLabel.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 11));

            statusLabels[i] = new JLabel("", JLabel.CENTER);
            statusLabels[i].setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));

            card.add(titleLabel);
            card.add(rateLabel);
            card.add(statusLabels[i]);
            roomsGrid.add(card);
        }

        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 12));
        actionPanel.add(new JLabel("Room to occupy:"));
        actionPanel.add(roomSpinner);

        JButton acceptButton = new JButton("Accept");
        acceptButton.addActionListener(e -> handleRoomSelection());
        actionPanel.add(acceptButton);

        add(roomsGrid, BorderLayout.CENTER);
        add(actionPanel, BorderLayout.SOUTH);
    }

    public final void refreshAvailability() {
        for (int i = 0; i < Hotel.TOTAL_ROOMS; i++) {
            Room room = hotel.getRooms().get(i);
            if (room.isAvailable()) {
                statusLabels[i].setText("Available");
                statusLabels[i].setForeground(new java.awt.Color(0, 128, 0));
            } else {
                statusLabels[i].setText("Not available");
                statusLabels[i].setForeground(new java.awt.Color(180, 0, 0));
            }
        }
    }

    private void handleRoomSelection() {
        int selectedRoom = (Integer) roomSpinner.getValue();
        if (hotel.isRoomOccupied(selectedRoom)) {
            JOptionPane.showMessageDialog(
                    this,
                    "Room " + selectedRoom + " is currently occupied.",
                    "Room Occupied",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        CheckInWindow checkInWindow = new CheckInWindow(hotel, selectedRoom, this::refreshAvailability);
        checkInWindow.setVisible(true);
    }
}
package ex84.gui;

import java.awt.BorderLayout;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import ex84.logic.EmployeeList;

public class PayrollWindow extends JFrame {

    public PayrollWindow(EmployeeList employeeList) {
        super("Employee Payroll");

        setSize(450, 300);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        String[] columns = {"FIRST NAME", "LAST NAME", "MONTHLY SALARY"};
        DefaultTableModel model = new DefaultTableModel(employeeList.toTableMatrix(), columns) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Employees"));

        JLabel totalLabel = new JLabel(
                "Total monthly payroll = $" + String.format("%.2f", employeeList.calculateTotalPayroll())
        );
        totalLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        totalLabel.setBorder(BorderFactory.createEmptyBorder(6, 12, 12, 12));

        add(scrollPane, BorderLayout.CENTER);
        add(totalLabel, BorderLayout.SOUTH);
    }
}
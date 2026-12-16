package ex84.gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import ex84.logic.Employee;
import ex84.logic.EmployeeList;
import ex84.logic.GenderType;
import ex84.logic.PositionType;

public class AddEmployeeWindow extends JFrame {

    private final EmployeeList employeeList;
    private final JTextField firstNameField;
    private final JTextField lastNameField;
    private final JComboBox<PositionType> positionCombo;
    private final JRadioButton maleRadio;
    private final JRadioButton femaleRadio;
    private final JTextField dailySalaryField;
    private final JSpinner workedDaysSpinner;
    private final JTextField otherIncomeField;
    private final JTextField healthField;
    private final JTextField pensionField;

    public AddEmployeeWindow(EmployeeList employeeList) {
        super("Add Employee");
        this.employeeList = employeeList;

        setSize(360, 440);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel formPanel = new JPanel(new GridLayout(9, 2, 6, 8));
        formPanel.setBorder(BorderFactory.createEmptyBorder(12, 12, 6, 12));

        firstNameField = new JTextField();
        lastNameField = new JTextField();
        positionCombo = new JComboBox<>(PositionType.values());

        maleRadio = new JRadioButton("Male", true);
        femaleRadio = new JRadioButton("Female");
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleRadio);
        genderGroup.add(femaleRadio);

        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        genderPanel.add(maleRadio);
        genderPanel.add(femaleRadio);

        dailySalaryField = new JTextField();
        workedDaysSpinner = new JSpinner(new SpinnerNumberModel(30, 1, 31, 1));
        otherIncomeField = new JTextField("0");
        healthField = new JTextField("0");
        pensionField = new JTextField("0");

        formPanel.add(new JLabel("First name:"));
        formPanel.add(firstNameField);
        formPanel.add(new JLabel("Last name:"));
        formPanel.add(lastNameField);
        formPanel.add(new JLabel("Position:"));
        formPanel.add(positionCombo);
        formPanel.add(new JLabel("Gender:"));
        formPanel.add(genderPanel);
        formPanel.add(new JLabel("Daily salary:"));
        formPanel.add(dailySalaryField);
        formPanel.add(new JLabel("Worked days (1-31):"));
        formPanel.add(workedDaysSpinner);
        formPanel.add(new JLabel("Other income:"));
        formPanel.add(otherIncomeField);
        formPanel.add(new JLabel("Health payment:"));
        formPanel.add(healthField);
        formPanel.add(new JLabel("Pension contribution:"));
        formPanel.add(pensionField);

        JButton addButton = new JButton("Add");
        JButton clearButton = new JButton("Clear");

        addButton.addActionListener(e -> saveEmployee());
        clearButton.addActionListener(e -> clearFields());

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 8));
        buttonPanel.add(clearButton);
        buttonPanel.add(addButton);

        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void saveEmployee() {
        try {
            String firstName = firstNameField.getText().trim();
            String lastName = lastNameField.getText().trim();
            if (firstName.isEmpty() || lastName.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "First name and last name are required.",
                        "Validation Error",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            PositionType position = (PositionType) positionCombo.getSelectedItem();
            GenderType gender = maleRadio.isSelected() ? GenderType.MALE : GenderType.FEMALE;
            double dailySalary = Double.parseDouble(dailySalaryField.getText().trim());
            int workedDays = (Integer) workedDaysSpinner.getValue();
            double otherIncome = Double.parseDouble(otherIncomeField.getText().trim());
            double healthPayment = Double.parseDouble(healthField.getText().trim());
            double pensionContribution = Double.parseDouble(pensionField.getText().trim());

            Employee employee = new Employee(
                    firstName,
                    lastName,
                    position,
                    gender,
                    dailySalary,
                    workedDays,
                    otherIncome,
                    healthPayment,
                    pensionContribution
            );
            employeeList.addEmployee(employee);

            JOptionPane.showMessageDialog(
                    this,
                    "Employee added successfully.",
                    "Information",
                    JOptionPane.INFORMATION_MESSAGE
            );
            clearFields();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Null field or invalid numeric format.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void clearFields() {
        firstNameField.setText("");
        lastNameField.setText("");
        positionCombo.setSelectedIndex(0);
        maleRadio.setSelected(true);
        dailySalaryField.setText("");
        workedDaysSpinner.setValue(30);
        otherIncomeField.setText("0");
        healthField.setText("0");
        pensionField.setText("0");
        firstNameField.requestFocusInWindow();
    }
}
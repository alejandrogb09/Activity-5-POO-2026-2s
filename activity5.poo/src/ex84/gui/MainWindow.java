package ex84.gui;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JSeparator;
import ex84.logic.EmployeeList;

public class MainWindow extends JFrame {

    private final EmployeeList employeeList;

    public MainWindow() {
        super("Payroll");
        this.employeeList = new EmployeeList();

        setSize(320, 380);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JMenuBar menuBar = new JMenuBar();
        JMenu optionsMenu = new JMenu("Menu");

        JMenuItem addEmployeeItem = new JMenuItem("Add employee");
        JMenuItem calculatePayrollItem = new JMenuItem("Calculate payroll");
        JMenuItem saveFileItem = new JMenuItem("Save file");

        addEmployeeItem.addActionListener(e -> new AddEmployeeWindow(employeeList).setVisible(true));
        calculatePayrollItem.addActionListener(e -> new PayrollWindow(employeeList).setVisible(true));
        saveFileItem.addActionListener(e -> savePayrollFile());

        optionsMenu.add(addEmployeeItem);
        optionsMenu.add(calculatePayrollItem);
        optionsMenu.add(new JSeparator());
        optionsMenu.add(saveFileItem);

        menuBar.add(optionsMenu);
        setJMenuBar(menuBar);
    }

    private void savePayrollFile() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

        int option = chooser.showOpenDialog(this);
        if (option == JFileChooser.APPROVE_OPTION) {
            File selectedDir = chooser.getSelectedFile();
            File outputFile = new File(selectedDir, "Nomina.txt");

            try (BufferedWriter writer = new BufferedWriter(
                    new OutputStreamWriter(new FileOutputStream(outputFile), StandardCharsets.UTF_8))) {
                writer.write(employeeList.toPayrollReportText());
                JOptionPane.showMessageDialog(
                        this,
                        "Payroll file saved at: " + outputFile.getAbsolutePath(),
                        "Message",
                        JOptionPane.INFORMATION_MESSAGE
                );
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(
                        this,
                        "Error saving file: " + ex.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }
}
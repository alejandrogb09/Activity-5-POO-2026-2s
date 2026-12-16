package ex84.logic;

import java.util.ArrayList;
import java.util.List;

public class EmployeeList {

    private final List<Employee> employees;

    public EmployeeList() {
        this.employees = new ArrayList<>();
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public double calculateTotalPayroll() {
        double total = 0.0;
        for (Employee employee : employees) {
            total += employee.calculateMonthlySalary();
        }
        return total;
    }

    public String[][] toTableMatrix() {
        String[][] matrix = new String[employees.size()][3];
        for (int i = 0; i < employees.size(); i++) {
            Employee emp = employees.get(i);
            matrix[i][0] = emp.getFirstName();
            matrix[i][1] = emp.getLastName();
            matrix[i][2] = String.format("%.2f", emp.calculateMonthlySalary());
        }
        return matrix;
    }

    public String toPayrollReportText() {
        StringBuilder sb = new StringBuilder();
        for (Employee emp : employees) {
            sb.append("First name = ").append(emp.getFirstName()).append(System.lineSeparator())
                    .append("Last name = ").append(emp.getLastName()).append(System.lineSeparator())
                    .append("Position = ").append(emp.getPosition()).append(System.lineSeparator())
                    .append("Gender = ").append(emp.getGender()).append(System.lineSeparator())
                    .append("Daily salary = $").append(String.format("%.2f", emp.getDailySalary())).append(System.lineSeparator())
                    .append("Worked days = ").append(emp.getWorkedDays()).append(System.lineSeparator())
                    .append("Other income = $").append(String.format("%.2f", emp.getOtherIncome())).append(System.lineSeparator())
                    .append("Health payment = $").append(String.format("%.2f", emp.getHealthPayment())).append(System.lineSeparator())
                    .append("Pension contribution = $").append(String.format("%.2f", emp.getPensionContribution())).append(System.lineSeparator())
                    .append("Monthly salary = $").append(String.format("%.2f", emp.calculateMonthlySalary())).append(System.lineSeparator())
                    .append("---------").append(System.lineSeparator());
        }
        sb.append("Total payroll = $").append(String.format("%.2f", calculateTotalPayroll()))
                .append(System.lineSeparator());
        return sb.toString();
    }
}
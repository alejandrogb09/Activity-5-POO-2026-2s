package ex84.logic;

public class Employee {

    private final String firstName;
    private final String lastName;
    private final PositionType position;
    private final GenderType gender;
    private final double dailySalary;
    private final int workedDays;
    private final double otherIncome;
    private final double healthPayment;
    private final double pensionContribution;

    public Employee(
            String firstName,
            String lastName,
            PositionType position,
            GenderType gender,
            double dailySalary,
            int workedDays,
            double otherIncome,
            double healthPayment,
            double pensionContribution) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.position = position;
        this.gender = gender;
        this.dailySalary = dailySalary;
        this.workedDays = workedDays;
        this.otherIncome = otherIncome;
        this.healthPayment = healthPayment;
        this.pensionContribution = pensionContribution;
    }

    public double calculateMonthlySalary() {
        return (dailySalary * workedDays) + otherIncome - healthPayment - pensionContribution;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public PositionType getPosition() {
        return position;
    }

    public GenderType getGender() {
        return gender;
    }

    public double getDailySalary() {
        return dailySalary;
    }

    public int getWorkedDays() {
        return workedDays;
    }

    public double getOtherIncome() {
        return otherIncome;
    }

    public double getHealthPayment() {
        return healthPayment;
    }

    public double getPensionContribution() {
        return pensionContribution;
    }
}
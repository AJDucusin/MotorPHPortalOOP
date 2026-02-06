package Models.EmployeeTypes;

import Models.Employee;


public class ContractualEmployee extends Employee {
    
    private double hourlyRate;
    private int hoursWorked;
    
    public ContractualEmployee(String employeeID, String email, String firstName, String lastName, String birthday, String address, String phone, String sss, String tin, String pagibig, String philhealth, String status, String designation, String supervisor, double hourlyRate, int hoursWorked) {
        super(employeeID, email, firstName, lastName, birthday, address, phone, sss, tin, pagibig, philhealth, status, designation, supervisor, 0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double computeSalary(double hourlyRate) {
        double computedSalary = hourlyRate * hoursWorked;
        return computedSalary;
    }
}

package Models.EmployeeTypes;

import Models.Employee;


public class ProbationaryEmployee extends Employee {
    
    private double dailyRate;
    private int daysWorked;
    
    public ProbationaryEmployee(String employeeID, String email, String firstName, String lastName, String birthday, String address, String phone, String sss, String tin, String pagibig, String philhealth, String status, String designation, String supervisor, double dailyRate, int daysWorked) {
        super(employeeID, email, firstName, lastName, birthday, address, phone, sss, tin, pagibig, philhealth, status, designation, supervisor, 0);
        this.dailyRate = dailyRate;
        this.daysWorked = daysWorked;
    }

    @Override
    public double computeSalary(double dailyRate) {
        double computedSalary = dailyRate * daysWorked;
        return computedSalary;
    }
    
}

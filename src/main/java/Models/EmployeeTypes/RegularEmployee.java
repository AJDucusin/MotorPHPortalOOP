package Models.EmployeeTypes;

import Models.Employee;


public class RegularEmployee extends Employee {
    
    private double riceSubsidy;
    private double clothingAllowance;
    private int leaveCredit;
    
    public RegularEmployee(String employeeID, String email, String firstName, String lastName, String birthday, String address, String phone, String sss, String tin, String pagibig, String philhealth, String status, String designation, String supervisor, double basicSalary, double riceSubsidy, double clothingAllowance, int leaveCredit) {
        super(employeeID, email, firstName, lastName, birthday, address, phone, sss, tin, pagibig, philhealth, status, designation, supervisor, basicSalary);
        this.riceSubsidy = riceSubsidy;
        this.clothingAllowance = clothingAllowance;
        this.leaveCredit = leaveCredit;
    }

    @Override
    public double computeSalary(double basicSalary) {
        double computedSalary = basicSalary + riceSubsidy + clothingAllowance;
        return computedSalary;
    }
    
    // For finance
    public double computeSalary(double basicSalary, double phoneAllowance, double overtimeRate, int overtimeHours) {
        double overtimePay = overtimeRate * overtimeHours;
        double computedSalary = basicSalary + phoneAllowance + overtimePay;
        
        return computedSalary;
    }
    
    // For HR
    public double computeSalary(double basicSalary, double overtimeRate, int overtimeHours) {
        double overtimePay = overtimeRate * overtimeHours;
        double computedSalary = basicSalary + overtimePay;
        
        return computedSalary;
    }
    
    // For IT
    public double computeSalary(double basicSalary, double phoneAllowance, double techAllowance, double overtimeRate, int overtimeHours) {
        double overtimePay = overtimeRate * overtimeHours;
        double computedSalary = basicSalary + phoneAllowance + techAllowance + overtimePay;
        
        return computedSalary;
    }
    
    // For Manger
    public double computeSalary(double basicSalary, double phoneAllowance) {
        double computedSalary = basicSalary + phoneAllowance;
        
        return computedSalary;
    }
}

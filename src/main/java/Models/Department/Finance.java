package Models.Department;

import Models.EmployeeTypes.RegularEmployee;


public class Finance extends RegularEmployee {
    
    private double phoneAllowance;
    private double overtimeRate;
    private int overtimeHours;
    
    public Finance (String employeeID, String email, String firstName, String lastName, String birthday, String address, String phone, String sss, String tin, String pagibig, String philhealth, String status, String designation, String supervisor, double basicSalary, double riceSubsidy, double clothingAllowance, int leaveCredit, double phoneAllowance, double overtimeRate, int overtimeHours)
    {
        super (employeeID, email, firstName, lastName, birthday, address, phone, sss, tin, pagibig, philhealth, status, designation, supervisor, basicSalary, riceSubsidy, clothingAllowance, leaveCredit);
        this.phoneAllowance = phoneAllowance;
        this.overtimeRate = overtimeRate;
        this.overtimeHours = overtimeHours;
    }
    
}

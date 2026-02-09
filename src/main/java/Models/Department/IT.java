package Models.Department;

import Models.EmployeeTypes.RegularEmployee;


public class IT extends RegularEmployee {
    
    private double phoneAllowance;
    private double overtimeRate;
    private int overtimeHours;
    private double techAllowance;
    
    public IT (String employeeID, String email, String firstName, String lastName, String birthday, String address, String phone, String sss, String tin, String pagibig, String philhealth, String status, String designation, String supervisor, double basicSalary, double riceSubsidy, double clothingAllowance, int leaveCredit, double phoneAllowance, double overtimeRate, int overtimeHours, double techAllowance)
    {
        super(employeeID, email, firstName, lastName, birthday, address, phone, sss, tin, pagibig, philhealth, status, designation, supervisor, basicSalary, riceSubsidy, clothingAllowance, leaveCredit);
        this.phoneAllowance = phoneAllowance;
        this.overtimeRate = overtimeRate;
        this.overtimeHours = overtimeHours;
        this.techAllowance = techAllowance;
    }
    
}

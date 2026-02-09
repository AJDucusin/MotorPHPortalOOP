package Models.Department;

import Models.EmployeeTypes.RegularEmployee;


public class Manager extends RegularEmployee {
    
    private double phoneAllowance;
    
    public Manager (String employeeID, String email, String firstName, String lastName, String birthday, String address, String phone, String sss, String tin, String pagibig, String philhealth, String status, String designation, String supervisor, double basicSalary, double riceSubsidy, double clothingAllowance, int leaveCredit, double phoneAllowance)
    {
        super(employeeID, email, firstName, lastName, birthday, address, phone, sss, tin, pagibig, philhealth, status, designation, supervisor, basicSalary, riceSubsidy, clothingAllowance, leaveCredit);
        this.phoneAllowance = phoneAllowance;
    }
    
}

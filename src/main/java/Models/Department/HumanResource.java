package Models.Department;

import Models.EmployeeTypes.RegularEmployee;


public class HumanResource extends RegularEmployee {
    
    private double overtimeRate;
    private int overtimeHours;
    
    public HumanResource (String employeeID, String email, String firstName, String lastName, String birthday, String address, String phone, String sss, String tin, String pagibig, String philhealth, String status, String designation, String supervisor, double basicSalary, double riceSubsidy, double clothingAllowance, double overtimeRate, int overtimeHours)
    {
        super(employeeID, email, firstName, lastName, birthday, address, phone, sss, tin, pagibig, philhealth, status, designation, supervisor, basicSalary, riceSubsidy, clothingAllowance);
        this.overtimeRate = overtimeRate;
        this.overtimeHours = overtimeHours;
    }
    
}

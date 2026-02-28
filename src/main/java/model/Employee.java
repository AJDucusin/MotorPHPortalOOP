package model;

import service.SalaryCalculator;

public abstract class Employee implements SalaryCalculator {
    
    protected String employeeID;
    protected String firstName;
    protected String lastName;
    protected String birthday;
    protected String address;
    protected String phone;
    protected String sss;
    protected String tin;
    protected String pagibig;
    protected String status;
    protected String designation;
    protected String supervisor;
    protected double basicSalary;
    protected double riceSubsidy;
    protected double phoneAllowance;
    protected double clothingAllowance;
    protected double grossSemiMonthlyRate;
    protected double hourlyRate;
    protected String philhealth;
    protected int leaveCredit;
    protected double techAllowance;
    protected double overtimeRate;
    protected double overtimeHours;
    
    public Employee() {}
    
    public Employee(String employeeID, String firstName, String lastName, String birthday, String address, String phone, String sss, String tin, String pagibig, String status, String designation, String supervisor, double basicSalary, double riceSubsidy, double phoneAllowance, double clothingAllowance, double grossSemiMonthlyRate, double hourlyRate, String philhealth, int leaveCredit, double techAllowance, double overtimeRate, double overtimeHours) {
        this.employeeID = employeeID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthday = birthday;
        this.address = address;
        this.phone = phone;
        this.sss = sss;
        this.tin = tin;
        this.pagibig = pagibig;
        this.status = status;
        this.designation = designation;
        this.supervisor = supervisor;
        this.basicSalary = basicSalary;
        this.riceSubsidy = riceSubsidy;
        this.phoneAllowance = phoneAllowance;
        this.clothingAllowance = clothingAllowance;
        this.grossSemiMonthlyRate = grossSemiMonthlyRate;
        this.hourlyRate = hourlyRate;
        this.philhealth = philhealth;
        this.leaveCredit = leaveCredit;
        this.techAllowance = techAllowance;
        this.overtimeRate = overtimeRate;
        this.overtimeHours = overtimeHours;
    }

    public String getEmployeeID() { return employeeID; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getBirthday() { return birthday; }
    public String getAddress() { return address; }
    public String getPhone() { return phone; }
    public String getSss() { return sss; }
    public String getTin() { return tin; }
    public String getPagibig() { return pagibig; }
    public String getStatus() { return status; }
    public String getDesignation() { return designation; }
    public String getSupervisor() { return supervisor; }
    public double getBasicSalary() { return basicSalary; }
    public double getRiceSubsidy() { return riceSubsidy; }
    public double getPhoneAllowance() { return phoneAllowance; }
    public double getClothingAllowance() { return clothingAllowance; }
    public double getGrossSemiMonthlyRate() { return grossSemiMonthlyRate; }
    public double getHourlyRate() { return hourlyRate; }
    public String getPhilhealth() { return philhealth; }
    public int getLeaveCredit() { return leaveCredit; }
    public double getTechAllowance() { return techAllowance; }
    public double getOvertimeRate() { return overtimeRate; }
    public double getOvertimeHours() { return overtimeHours; }
    
    public void setEmployeeID(String employeeID) { this.employeeID = employeeID; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setBirthday(String birthday) { this.birthday = birthday; }
    public void setAddress(String address) { this.address = address; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setSss(String sss) { this.sss = sss; }
    public void setTin(String tin) { this.tin = tin; }
    public void setPagibig(String pagibig) { this.pagibig = pagibig; }
    public void setStatus(String status) { this.status = status; }
    public void setDesignation(String designation) { this.designation = designation; }
    public void setSupervisor(String supervisor) { this.supervisor = supervisor; }
    public void setBasicSalary(double basicSalary) { this.basicSalary = basicSalary; }
    public void setRiceSubsidy(double riceSubsidy) { this.riceSubsidy = riceSubsidy; }
    public void setPhoneAllowance(double phoneAllowance) { this.phoneAllowance = phoneAllowance; }
    public void setClothingAllowance(double clothingAllowance) { this.clothingAllowance = clothingAllowance; }
    public void setGrossSemiMonthlyRate(double grossSemiMonthlyRate) { this.grossSemiMonthlyRate = grossSemiMonthlyRate; }
    public void setHourlyRate(double hourlyRate) { this.hourlyRate = hourlyRate; }
    public void setPhilhealth(String philhealth) { this.philhealth = philhealth; }
    public void setLeaveCredit(int leaveCredit) { this.leaveCredit = leaveCredit; }
    public void setTechAllowance(double techAllowance) { this.techAllowance = techAllowance; }
    public void setOvertimeRate(double overtimeRate) { this.overtimeRate = overtimeRate; }
    public void setOvertimeHours(double overtimeHours) { this.overtimeHours = overtimeHours; }
    
    
    
}
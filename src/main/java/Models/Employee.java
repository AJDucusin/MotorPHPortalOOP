package Models;

import Interface.SalaryCalculator;


public abstract class Employee implements SalaryCalculator {
    
    // Fields
    private String employeeID;
    private String email;
    private String firstName;
    private String lastName;
    private String birthday;
    private String address;
    private String phone;
    private String sss;
    private String tin;
    private String pagibig;
    private String philhealth;
    private String status;
    private String designation;
    private String supervisor;
    private double basicSalary;
    
    // Constructors
    public Employee() {}
    
    public Employee(
            String employeeID,
            String email,
            String firstName,
            String lastName,
            String birthday,
            String address,
            String phone,
            String sss,
            String tin,
            String pagibig,
            String philhealth,
            String status,
            String designation,
            String supervisor,
            double basicSalary
    )
    {
        this.employeeID = employeeID;
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthday = birthday;
        this.address = address;
        this.phone = phone;
        this.sss = sss;
        this.tin = tin;
        this.pagibig = pagibig;
        this.philhealth = philhealth;
        this.status = status;
        this.designation = designation;
        this.supervisor = supervisor;
        this.basicSalary = basicSalary;
    }
    
    // Getters
    public String getEmployeeID()
    {
        return employeeID;
    }
    public String getEmail()
    {
        return email;
    }
    public String getFirstName()
    {
        return firstName;
    }
    public String getLastName()
    {
        return lastName;
    }
    public String getBirthday()
    {
        return birthday;
    }
    public String getAddress()
    {
        return address;
    }
    public String getPhone()
    {
        return phone;
    }
    public String getSss()
    {
        return sss;
    }
    public String getTin()
    {
        return tin;
    }
    public String getPagibig()
    {
        return pagibig;
    }
    public String getPhilhealth()
    {
        return philhealth;
    }
    public String getStatus()
    {
        return status;
    }
    public String getDesignation()
    {
        return designation;
    }
    public String getSupervisor()
    {
        return supervisor;
    }
    public double getBasicSalary()
    {
        return basicSalary;
    }
    
    // Setters
    public void setEmployeeID(String employeeID)
    {
        this.employeeID = employeeID;
    }
    public void setEmail(String email)
    {
        this.email = email;
    }
    public void setFirstName(String firstName)
    {
        this.firstName = firstName;
    }
    public void setLastName(String lastName)
    {
        this.lastName = lastName;
    }
    public void setBirthday(String birthday)
    {
        this.birthday = birthday;
    }
    public void setAddress(String address)
    {
        this.address = address;
    }
    public void setPhone(String phone)
    {
        this.phone = phone;
    }
    public void setSss(String sss)
    {
        this.sss = sss;
    }
    public void setTin(String tin)
    {
        this.tin = tin;
    }
    public void setPagibig(String pagibig)
    {
        this.pagibig = pagibig;
    }
    public void setPhilhealth(String philhealth)
    {
        this.philhealth = philhealth;
    }
    public void setStatus(String status)
    {
        this.status = status;
    }
    public void setDesignation(String designation)
    {
        this.designation = designation;
    }
    public void setSupervisor(String supervisor)
    {
        this.supervisor = supervisor;
    }
    public void setBasicSalary(double basicSalary)
    {
        this.basicSalary = basicSalary;
    }
    
    // Methods
    public double computeSalary(double basicSalary, double workedDays) {
        double computedSalary = basicSalary * workedDays;
        return computedSalary;
    }
    
}

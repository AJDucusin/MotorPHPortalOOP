package service;

import model.Employee;

public class PayrollService {
    
    private DeductionService deductionService;
    
    public PayrollService() {
        this.deductionService = new DeductionService();
    }
    
    public double computeGross(Employee employee) {
        return employee.computeSalary();
    }
    
    public double computeDeductions(Employee employee) {
        return deductionService.computeTotalDeductions(employee.computeSalary());
    }
    
    public double computeNet(Employee employee) {
        double gross = computeGross(employee);
        return gross = deductionService.computeTotalDeductions(gross);
    }
    
}

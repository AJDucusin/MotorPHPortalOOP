package service;

public class DeductionService {
    
    public double computeSSS(double grossSalary) {
        return grossSalary * 0.055;
    }
    
    public double computePhilHealth(double grossSalary) {
        return grossSalary * 0.025;
    }
    
    public double computePagibig(double grossSalary) {
        double contribution = grossSalary * 0.02;
        return Math.min(contribution, 100);
    }
    
    public double computeTax(double grossSalary) {
        if (grossSalary <= 20833) {
            return 0;
        } else if (grossSalary <= 33333) {
            return grossSalary * 0.15;
        } else if (grossSalary <= 66667) {
            return grossSalary * 0.20;
        } else {
            return grossSalary * 0.25;
        }
    }
    
    public double computeTotalDeductions(double grossSalary) {
        return computeSSS(grossSalary)
                + computePhilHealth(grossSalary)
                + computePagibig(grossSalary)
                + computeTax(grossSalary);
    }
}

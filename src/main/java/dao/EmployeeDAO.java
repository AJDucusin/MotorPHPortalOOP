package dao;

import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import model.Employee;
import model.IT;
import utils.FileRegistry;

public class EmployeeDAO {
    private final String EMPLOYEE_CSV_PATH = FileRegistry.EMPLOYEE_DATABASE.getPath();
    
    public List<Employee> getAllEmployees() {
        List<Employee> employees = new ArrayList();
        try (CSVReader reader = new CSVReader(new FileReader(EMPLOYEE_CSV_PATH))) {
            String[] data;
            reader.readNext(); //iniskip neto ang header
            while ((data = reader.readNext()) != null) {
                Employee employee = new Employee(
                        data[0], //employeeID
                        data[1], //firstName
                        data[2], //lastName
                        data[3], //birthday
                        data[4], //address
                        data[5], //phone
                        data[6], //sss
                        data[7], //tin
                        data[8], //pagibig
                        data[9], //status
                        data[10], //designation
                        data[11], //supervisor
                        Double.parseDouble(data[12]), //basicSalary
                        Double.parseDouble(data[13]), //riceSubsidy
                        Double.parseDouble(data[14]), //phoneAllowance
                        Double.parseDouble(data[15]), //clothingAllowance
                        Double.parseDouble(data[16]), //grossSemiMonthlyRate
                        Double.parseDouble(data[17]), //hourlyRate
                        data[18], //philhealth
                        Integer.parseInt(data[19]), //leaveCredit
                        Double.parseDouble(data[20]), //techAllowance
                        Double.parseDouble(data[21]), //overtimeRate
                        Integer.parseInt(data[22]) //overtimeHours
                ) {
                    @Override
                    public double computeSalary() {
                        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
                    }
                };
                employees.add(employee);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return employees;
    }
}
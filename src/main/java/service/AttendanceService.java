package service;

import com.opencsv.CSVWriter;
import java.io.FileWriter;
import java.time.LocalDate;
import java.util.UUID;
import utils.FileRegistry;

public class AttendanceService {
    private final String ATTENDANCE_LOGS_CSV_PATH = FileRegistry.ATTENDANCE_LOGS.getPath();
    
    public void timeIn(String employeeId) {
        try (CSVWriter writer = new CSVWriter(new FileWriter(ATTENDANCE_LOGS_CSV_PATH))) {
            String[] record = {
                UUID.randomUUID().toString(),
                LocalDate.now().toString(),
                LocalDate.now().toString(),
                ""
            };
            writer.writeNext(record);
        } catch(Exception ex) {
            ex.printStackTrace();
        }
    }
}

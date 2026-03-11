package model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class AttendanceRecord {
    
    private int id;
    private int employeeId;
    private LocalDate date;
    private LocalDateTime timeIn;
    private LocalDateTime timeOut;
    private double workHours;
    private long lateMinutes;
    private long undertimeMinutes;
    
    //private AttendanceStatus status;
    private static final LocalTime STANDARD_TIME_IN = LocalTime.of(8,0);
    private static final LocalTime STANDARD_TIME_OUT = LocalTime.of(17, 0);
    
    public AttendanceRecord(int id, int employeeId) {
        this.id = id;
        this.employeeId = employeeId;
        this.date = LocalDate.now();
        //this.status = AttendanceStatus.ABSENT;
    }
}

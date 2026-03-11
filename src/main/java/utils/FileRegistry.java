package utils;

public enum FileRegistry {
    EMPLOYEE_DATABASE("src/main/java/csv/usersdb.csv"),
    CREDENTIALS_DATABASE("src/main/java/csv/credentials.csv"),
    ATTENDANCE_LOGS("src/main/java/csv/attendance.csv");
    
    private final String path;
    
    FileRegistry(String path) {
        this.path = path;
    }
    
    public String getPath() {
        return path;
    }
}

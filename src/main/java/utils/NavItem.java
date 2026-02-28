package utils;

public enum NavItem {
    HOME("HOME"),
    TIME_TRACKING("Time-in Time-out"),
    PROFILE("My Profile"),
    SCHEDULE("View Salary"),
    ADMIN("Update/Delete Profile"),
    EXIT("Exit Portal");
    
    private final String label;
    
    NavItem(String label) {
        this.label = label;
    }
    
    public String getLabel() {
        return label;
    }
}
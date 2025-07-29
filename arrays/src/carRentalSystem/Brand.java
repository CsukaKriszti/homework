package carRentalSystem;

public enum Brand {
    TRABANT("Trabant"),
    MERCEDES("Mercedes"),
    BMW("BMW");

    private final String displayName;

    Brand(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
package model;

public enum ImportanceLevel {
    LOW,
    MEDIUM,
    HIGH;

    public String toString(){
        return switch (this) {
            case LOW -> "!";
            case MEDIUM -> "!!";
            case HIGH -> "!!!";
        };
    }
}

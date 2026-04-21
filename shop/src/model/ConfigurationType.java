package model;

public enum ConfigurationType {
    RAM("RAM", false),
    PROCESSOR("Processor", false),
    COLOR("Color", false),
    ACCESSORIES("Accessories", true),
    SCREEN_SIZE("Screen Size", false);
    private final String name;
    private final boolean multipleChoice;

    ConfigurationType(String name, boolean multipleChoice) {
        this.name = name;
        this.multipleChoice = multipleChoice;
    }

    public String getName() {
        return name;
    }

    public boolean isMultipleChoice() {
        return multipleChoice;
    }
}
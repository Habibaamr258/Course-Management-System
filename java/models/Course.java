package models;

public  class Course {
    private String code;
    private String name;
    private String description;
    private String startDate;
    private String endDate;
    private int durationInDays;
    private double price;

    public Course(String code, String name, String description,
                  String startDate, String endDate, int durationInDays, double price) {
        this.code = code;
        this.name = name;
        this.description = description;
        this.startDate = startDate;
        this.endDate = endDate;
        this.durationInDays = durationInDays;
        this.price = price;
    }

    // Getters
    public String getCode() { return code; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getStartDate() { return startDate; }
    public String getEndDate() { return endDate; }
    public int getDurationInDays() { return durationInDays; }
    public double getPrice() { return price; }

    // Setters
    public void setName(String name) {
        this.name = name;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }
    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }
    public void setDurationInDays(int durationInDays) { this.durationInDays = durationInDays; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        return code + "," + name + "," + description + "," + startDate + "," + endDate + "," + durationInDays + "," + price;
    }
}

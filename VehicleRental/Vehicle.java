// Stores the details of one vehicle in the rental system.
public class Vehicle {
    private String name;
    private String brand;
    private Boolean available;
    private Integer year;
    private Boolean insuranceIncluded;
    private Double dailyRate;

    // Creates a vehicle and marks it as available for rent.
    public Vehicle(String name, String brand) {
        this.name = name;
        this.brand = brand;
        this.available = true;
    }

    // Returns the model name.
    public String getName() {
        return name;
    }

    // Changes the model name.
    public void setName(String name) {
        this.name = name;
    }

    // Returns the manufacturer.
    public String getBrand() {
        return brand;
    }

    // Changes the manufacturer.
    public void setBrand(String brand) {
        this.brand = brand;
    }

    // Returns whether the vehicle can be rented.
    public Boolean getAvailable() {
        return available;
    }

    // Updates the availability after a rental or return.
    public void setAvailable(Boolean available) {
        this.available = available;
    }

    // Returns the manufacturing year.
    public Integer getYear() {
        return year;
    }

    // Sets the manufacturing year.
    public void setYear(Integer year) {
        this.year = year;
    }

    // Returns whether the daily rate includes insurance.
    public Boolean getInsuranceIncluded() {
        return insuranceIncluded;
    }

    // Sets the insurance option.
    public void setInsuranceIncluded(Boolean insuranceIncluded) {
        this.insuranceIncluded = insuranceIncluded;
    }

    // Returns the rental price per day.
    public Double getDailyRate() {
        return dailyRate;
    }

    // Sets the rental price per day.
    public void setDailyRate(Double dailyRate) {
        this.dailyRate = dailyRate;
    }
}


package in.kce.wad.model;

public class Rental {

    private int id;
    private String carModel;
    private int days;
    private double ratePerDay;
    private String driver;

    public Rental() {
    }

    public Rental(String carModel, int days,
                  double ratePerDay, String driver) {
        this.carModel = carModel;
        this.days = days;
        this.ratePerDay = ratePerDay;
        this.driver = driver;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCarModel() {
        return carModel;
    }

    public void setCarModel(String carModel) {
        this.carModel = carModel;
    }

    public int getDays() {
        return days;
    }

    public void setDays(int days) {
        this.days = days;
    }

    public double getRatePerDay() {
        return ratePerDay;
    }

    public void setRatePerDay(double ratePerDay) {
        this.ratePerDay = ratePerDay;
    }

    public String getDriver() {
        return driver;
    }

    public void setDriver(String driver) {
        this.driver = driver;
    }

    public double getTotalAmount() {
        return days * ratePerDay;
    }
}

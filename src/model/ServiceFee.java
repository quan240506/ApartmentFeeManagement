package model;

public class ServiceFee {

    private int id;
    private String feeName;
    private String unit;
    private double unitPrice;

    public ServiceFee() {
    }

    public ServiceFee(
            int id,
            String feeName,
            String unit,
            double unitPrice
    ) {
        this.id = id;
        this.feeName = feeName;
        this.unit = unit;
        this.unitPrice = unitPrice;
    }

    public ServiceFee(
            String feeName,
            String unit,
            double unitPrice
    ) {
        this.feeName = feeName;
        this.unit = unit;
        this.unitPrice = unitPrice;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFeeName() {
        return feeName;
    }

    public void setFeeName(String feeName) {
        this.feeName = feeName;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    @Override
    public String toString() {
        return feeName;
    }
}
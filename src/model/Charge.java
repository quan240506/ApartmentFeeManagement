package model;

import java.util.Date;

public class Charge {

    private int id;
    private int apartmentId;
    private int serviceFeeId;
    private double quantity;
    private double totalAmount;
    private Date createdDate;
    private Date dueDate;
    private String status;

    public Charge() {
    }

    public Charge(
            int id,
            int apartmentId,
            int serviceFeeId,
            double quantity,
            double totalAmount,
            Date createdDate,
            Date dueDate,
            String status
    ) {
        this.id = id;
        this.apartmentId = apartmentId;
        this.serviceFeeId = serviceFeeId;
        this.quantity = quantity;
        this.totalAmount = totalAmount;
        this.createdDate = createdDate;
        this.dueDate = dueDate;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getApartmentId() {
        return apartmentId;
    }

    public void setApartmentId(int apartmentId) {
        this.apartmentId = apartmentId;
    }

    public int getServiceFeeId() {
        return serviceFeeId;
    }

    public void setServiceFeeId(int serviceFeeId) {
        this.serviceFeeId = serviceFeeId;
    }

    public double getQuantity() {
        return quantity;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Date getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
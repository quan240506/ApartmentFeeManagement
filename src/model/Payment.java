package model;

import java.util.Date;

public class Payment {

    private int id;
    private int chargeId;
    private Date paymentDate;

    public Payment() {
    }

    public Payment(int id, int chargeId, Date paymentDate) {
        this.id = id;
        this.chargeId = chargeId;
        this.paymentDate = paymentDate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getChargeId() {
        return chargeId;
    }

    public void setChargeId(int chargeId) {
        this.chargeId = chargeId;
    }

    public Date getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(Date paymentDate) {
        this.paymentDate = paymentDate;
    }
}
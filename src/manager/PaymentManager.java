package manager;

import java.util.List;
import model.Payment;
import storage.XMLUtil;
import util.FilePath;

public class PaymentManager {

    private List<Payment> payments;

    public PaymentManager() {
        loadData();
    }

    private void loadData() {
        payments = XMLUtil.readFromXML(FilePath.PAYMENTS);
    }

    public List<Payment> getAll() {
        return payments;
    }

    public Payment findById(int id) {
        for (Payment payment : payments) {
            if (payment.getId() == id) {
                return payment;
            }
        }

        return null;
    }

    public Payment findByChargeId(int chargeId) {
        for (Payment payment : payments) {
            if (payment.getChargeId() == chargeId) {
                return payment;
            }
        }

        return null;
    }

    public boolean isChargePaid(int chargeId) {
        return findByChargeId(chargeId) != null;
    }

    public boolean insert(Payment payment) {
        if (payment == null) {
            return false;
        }

        if (isChargePaid(payment.getChargeId())) {
            return false;
        }

        payment.setId(generateNextId());
        payments.add(payment);
        saveData();

        return true;
    }

    public boolean update(Payment updatedPayment) {
        if (updatedPayment == null) {
            return false;
        }

        for (int i = 0; i < payments.size(); i++) {
            Payment currentPayment = payments.get(i);

            if (currentPayment.getId() == updatedPayment.getId()) {

                for (Payment payment : payments) {
                    boolean sameCharge =
                            payment.getChargeId()
                            == updatedPayment.getChargeId();

                    boolean differentPayment =
                            payment.getId()
                            != updatedPayment.getId();

                    if (sameCharge && differentPayment) {
                        return false;
                    }
                }

                payments.set(i, updatedPayment);
                saveData();

                return true;
            }
        }

        return false;
    }

    public boolean delete(int id) {
        for (int i = 0; i < payments.size(); i++) {
            if (payments.get(i).getId() == id) {
                payments.remove(i);
                saveData();

                return true;
            }
        }

        return false;
    }

    private int generateNextId() {
        int maxId = 0;

        for (Payment payment : payments) {
            if (payment.getId() > maxId) {
                maxId = payment.getId();
            }
        }

        return maxId + 1;
    }

    private void saveData() {
        XMLUtil.writeToXML(
                FilePath.PAYMENTS,
                payments
        );
    }
}
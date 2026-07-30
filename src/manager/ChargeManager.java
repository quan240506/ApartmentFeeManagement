package manager;

import java.util.List;
import model.Charge;
import storage.XMLUtil;
import util.FilePath;

public class ChargeManager {

    private List<Charge> charges;

    public ChargeManager() {
        loadData();
    }

    private void loadData() {
        charges = XMLUtil.readFromXML(FilePath.CHARGES);
    }

    private void saveData() {
        XMLUtil.writeToXML(FilePath.CHARGES, charges);
    }

    public List<Charge> getAll() {
        return charges;
    }

    public Charge findById(int id) {
        for (Charge charge : charges) {
            if (charge.getId() == id) {
                return charge;
            }
        }
        return null;
    }

    public boolean insert(Charge charge) {
        if (charge == null) {
            return false;
        }

        charge.setId(generateNextId());

        if (charge.getStatus() == null || charge.getStatus().trim().isEmpty()) {
            charge.setStatus("Chưa thanh toán");
        }

        charges.add(charge);
        saveData();
        return true;
    }

    public boolean update(Charge updatedCharge) {

        for (int i = 0; i < charges.size(); i++) {

            if (charges.get(i).getId() == updatedCharge.getId()) {

                charges.set(i, updatedCharge);
                saveData();
                return true;
            }
        }

        return false;
    }

    public boolean delete(int id) {

        for (int i = 0; i < charges.size(); i++) {

            if (charges.get(i).getId() == id) {

                charges.remove(i);
                saveData();
                return true;
            }
        }

        return false;
    }

    public List<Charge> getUnpaidCharges() {

        List<Charge> result = new java.util.ArrayList<>();

        for (Charge charge : charges) {

            if ("Chưa thanh toán".equalsIgnoreCase(charge.getStatus())) {
                result.add(charge);
            }
        }

        return result;
    }

    public boolean markAsPaid(int chargeId) {

        Charge charge = findById(chargeId);

        if (charge == null) {
            return false;
        }

        charge.setStatus("Đã thanh toán");

        saveData();

        return true;
    }

    private int generateNextId() {

        int max = 0;

        for (Charge charge : charges) {

            if (charge.getId() > max) {
                max = charge.getId();
            }
        }

        return max + 1;
    }
}
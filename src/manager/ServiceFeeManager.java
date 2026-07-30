/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package manager;
import model.ServiceFee;
import storage.XMLUtil;
import util.FilePath;

import java.util.ArrayList;
import java.util.List;

public class ServiceFeeManager {

    private List<ServiceFee> fees;

    public ServiceFeeManager() {

        fees = XMLUtil.readFromXML(FilePath.SERVICE_FEES);

        if (fees == null) {
            fees = new ArrayList<>();
        }
    }

    //Lấy toàn bộ phí
    public List<ServiceFee> getAll() {
        return fees;
    }

    // Thêm loại phí
    public boolean insert(ServiceFee fee) {

        // Không cho trùng tên phí
        for (ServiceFee f : fees) {

            if (f.getFeeName().equalsIgnoreCase(fee.getFeeName())) {
                return false;
            }

        }

        //ID tăng
        int max = 0;

        for (ServiceFee f : fees) {

            if (f.getId() > max) {
                max = f.getId();
            }

        }

        fee.setId(max + 1);

        fees.add(fee);

        XMLUtil.writeToXML(FilePath.SERVICE_FEES, fees);

        return true;
    }

    //Cập nhật
    public boolean update(ServiceFee fee) {

        for (int i = 0; i < fees.size(); i++) {

            if (fees.get(i).getId() == fee.getId()) {

                fees.set(i, fee);

                XMLUtil.writeToXML(FilePath.SERVICE_FEES, fees);

                return true;
            }

        }

        return false;
    }

    //Xóa
    public boolean delete(int id) {

        for (int i = 0; i < fees.size(); i++) {

            if (fees.get(i).getId() == id) {

                fees.remove(i);

                XMLUtil.writeToXML(FilePath.SERVICE_FEES, fees);

                return true;
            }

        }

        return false;
    }

    //Tìm theo tên
    public List<ServiceFee> searchByName(String keyword) {

        List<ServiceFee> list = new ArrayList<>();

        keyword = keyword.toLowerCase();

        for (ServiceFee f : fees) {

            if (f.getFeeName() != null &&
                f.getFeeName().toLowerCase().contains(keyword)) {

                list.add(f);

            }

        }

        return list;
    }

    //Tìm theo giá
    public List<ServiceFee> searchByPrice(double min, double max) {

        List<ServiceFee> list = new ArrayList<>();

        for (ServiceFee f : fees) {

            if (f.getUnitPrice() >= min &&
                f.getUnitPrice() <= max) {

                list.add(f);

            }

        }

        return list;
    }

    //Thống kê
    public int getTotalFee() {

        return fees.size();

    }

    //Giá max
    public double getMaxPrice() {

        double max = 0;

        for (ServiceFee f : fees) {

            if (f.getUnitPrice() > max) {

                max = f.getUnitPrice();

            }

        }

        return max;
    }

    //Giá nhỏ nhất
    public double getMinPrice() {

        if (fees.isEmpty()) {
            return 0;
        }

        double min = fees.get(0).getUnitPrice();

        for (ServiceFee f : fees) {

            if (f.getUnitPrice() < min) {

                min = f.getUnitPrice();

            }

        }

        return min;
    }

}
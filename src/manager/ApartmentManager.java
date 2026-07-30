/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package manager;

import model.Apartment;
import storage.XMLUtil;
import util.FilePath;

import java.util.ArrayList;
import java.util.List;

public class ApartmentManager {

    private List<Apartment> apartments;

    public ApartmentManager() {
        apartments = XMLUtil.readFromXML(FilePath.APARTMENTS);

        if (apartments == null) {
            apartments = new ArrayList<>();
        }
    }

    // Lấy toàn bộ căn hộ
    public List<Apartment> getAll() {
        return apartments;
    }

    // Thêm căn hộ
    public boolean insert(Apartment apartment) {

        // Kiểm tra mã căn hộ trùng
        for (Apartment a : apartments) {
            if (a.getApartmentCode().equalsIgnoreCase(apartment.getApartmentCode())) {
                return false;
            }
        }

        // Tự tăng ID
        int maxId = 0;
        for (Apartment a : apartments) {
            if (a.getId() > maxId) {
                maxId = a.getId();
            }
        }

        apartment.setId(maxId + 1);

        apartments.add(apartment);

        XMLUtil.writeToXML(FilePath.APARTMENTS, apartments);

        return true;
    }

    // Cập nhật
    public boolean update(Apartment apartment) {

        for (int i = 0; i < apartments.size(); i++) {

            if (apartments.get(i).getId() == apartment.getId()) {

                apartments.set(i, apartment);

                XMLUtil.writeToXML(FilePath.APARTMENTS, apartments);

                return true;
            }
        }

        return false;
    }

    // Xóa
    public boolean delete(int id) {

        for (Apartment a : apartments) {

            if (a.getId() == id) {

                apartments.remove(a);

                XMLUtil.writeToXML(FilePath.APARTMENTS, apartments);

                return true;
            }
        }

        return false;
    }

    // Tìm kiếm theo tên chủ hộ (gần đúng)
    public List<Apartment> searchByOwner(String keyword) {

        List<Apartment> result = new ArrayList<>();

        keyword = keyword.toLowerCase();

        for (Apartment a : apartments) {

            if (a.getOwnerName().toLowerCase().contains(keyword)) {

                result.add(a);
            }
        }

        return result;
    }

    // Tìm kiếm theo tầng
    public List<Apartment> searchByFloor(int floor) {

        List<Apartment> result = new ArrayList<>();

        for (Apartment a : apartments) {

            if (a.getFloor() == floor) {

                result.add(a);
            }
        }

        return result;
    }

    // Tìm kiếm theo khoảng diện tích
    public List<Apartment> searchByArea(double min, double max) {

        List<Apartment> result = new ArrayList<>();

        for (Apartment a : apartments) {

            if (a.getArea() >= min && a.getArea() <= max) {

                result.add(a);
            }
        }

        return result;
    }

    // Thống kê tổng số căn hộ
    public int getTotalApartment() {

        return apartments.size();
    }
}

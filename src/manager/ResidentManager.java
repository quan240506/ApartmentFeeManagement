/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package manager;
import model.Resident;
import storage.XMLUtil;
import util.FilePath;

import java.util.ArrayList;
import java.util.List;

public class ResidentManager {

    private List<Resident> residents;

    public ResidentManager() {
        residents = XMLUtil.readFromXML(FilePath.RESIDENTS);

        if (residents == null) {
            residents = new ArrayList<>();
        }
    }

    // Lấy danh sách cư dân
    public List<Resident> getAll() {
        return residents;
    }

    // Thêm cư dân
    public boolean insert(Resident resident) {

        // Không cho trùng CCCD
        for (Resident r : residents) {

            if (r.getCitizenId().equals(resident.getCitizenId())) {
                return false;
            }

        }

        // Sinh ID tự tăng
        int max = 0;

        for (Resident r : residents) {

            if (r.getId() > max) {
                max = r.getId();
            }

        }

        resident.setId(max + 1);

        residents.add(resident);

        XMLUtil.writeToXML(FilePath.RESIDENTS, residents);

        return true;
    }

    // Sửa cư dân
    public boolean update(Resident resident) {

        for (int i = 0; i < residents.size(); i++) {

            if (residents.get(i).getId() == resident.getId()) {

                residents.set(i, resident);

                XMLUtil.writeToXML(FilePath.RESIDENTS, residents);

                return true;

            }

        }

        return false;
    }

    // Xóa cư dân
    public boolean delete(int id) {

        for (int i = 0; i < residents.size(); i++) {

            if (residents.get(i).getId() == id) {

                residents.remove(i);

                XMLUtil.writeToXML(FilePath.RESIDENTS, residents);

                return true;

            }

        }

        return false;
    }

    // Tìm theo tên
    public List<Resident> searchByName(String keyword) {

        List<Resident> result = new ArrayList<>();

        keyword = keyword.toLowerCase();

        for (Resident r : residents) {

            if (r.getFullName() != null &&
                    r.getFullName().toLowerCase().contains(keyword)) {

                result.add(r);

            }

        }

        return result;
    }

    // Tìm theo CCCD
    public Resident searchByCitizenId(String citizenId) {

        for (Resident r : residents) {

            if (r.getCitizenId().equals(citizenId)) {

                return r;

            }

        }

        return null;
    }

    // Đếm số cư dân
    public int getTotalResident() {

        return residents.size();

    }

    // Lấy cư dân theo căn hộ
 // Lấy cư dân theo mã căn hộ
public List<Resident> getResidentsByApartment(String apartmentCode) {

    List<Resident> list = new ArrayList<>();

    for (Resident r : residents) {

        if (r.getApartmentCode() != null &&
                r.getApartmentCode().equalsIgnoreCase(apartmentCode)) {

            list.add(r);

        }

    }

    return list;
}

}
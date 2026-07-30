/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import java.util.Date;

public class Resident {

    private int id;
    private String fullName;
    private String citizenId;      // CCCD
    private String phone;
    private String apartmentCode;  // Mã căn hộ
    private Date birthDate;        // Ngày sinh

    public Resident() {
    }

    public Resident(int id, String fullName, String citizenId,
                    String phone, String apartmentCode, Date birthDate) {
        this.id = id;
        this.fullName = fullName;
        this.citizenId = citizenId;
        this.phone = phone;
        this.apartmentCode = apartmentCode;
        this.birthDate = birthDate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getCitizenId() {
        return citizenId;
    }

    public void setCitizenId(String citizenId) {
        this.citizenId = citizenId;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getApartmentCode() {
        return apartmentCode;
    }

    public void setApartmentCode(String apartmentCode) {
        this.apartmentCode = apartmentCode;
    }

    public Date getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(Date birthDate) {
        this.birthDate = birthDate;
    }

    @Override
    public String toString() {
        return fullName + " - " + apartmentCode;
    }
}
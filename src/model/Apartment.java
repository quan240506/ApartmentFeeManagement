/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import java.util.Date;
/**
 *
 * @author Administrator
 */
public class Apartment {

    private int id;
    private String apartmentCode;
    private String ownerName;
    private int floor;
    private double area;
    private Date moveInDate;
    private String status;

    public Apartment() {
    }

    public Apartment(int id, String apartmentCode, String ownerName,
                     int floor, double area,
                     Date moveInDate, String status) {
        this.id = id;
        this.apartmentCode = apartmentCode;
        this.ownerName = ownerName;
        this.floor = floor;
        this.area = area;
        this.moveInDate = moveInDate;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getApartmentCode() {
        return apartmentCode;
    }

    public void setApartmentCode(String apartmentCode) {
        this.apartmentCode = apartmentCode;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public int getFloor() {
        return floor;
    }

    public void setFloor(int floor) {
        this.floor = floor;
    }

    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        this.area = area;
    }

    public Date getMoveInDate() {
        return moveInDate;
    }

    public void setMoveInDate(Date moveInDate) {
        this.moveInDate = moveInDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return apartmentCode + " - " + ownerName;
    }
}
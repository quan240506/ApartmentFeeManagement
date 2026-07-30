/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package storage;
import java.beans.XMLDecoder;
import java.beans.XMLEncoder;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class XMLUtil {

    // Ghi danh sách đối tượng xuống XML
    public static <T> void writeToXML(String fileName, List<T> list) {

        try (XMLEncoder encoder = new XMLEncoder(
                new BufferedOutputStream(new FileOutputStream(fileName)))) {

            encoder.writeObject(list);

        } catch (IOException e) {
            System.out.println("Lỗi ghi file XML: " + e.getMessage());
        }
    }

    // Đọc danh sách đối tượng từ XML
    @SuppressWarnings("unchecked")
    public static <T> List<T> readFromXML(String fileName) {

        File file = new File(fileName);

        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (XMLDecoder decoder = new XMLDecoder(
                new BufferedInputStream(new FileInputStream(file)))) {

            Object obj = decoder.readObject();

            if (obj instanceof List<?>) {
                return (List<T>) obj;
            }

        } catch (Exception e) {
            System.out.println("Lỗi đọc file XML: " + e.getMessage());
        }

        return new ArrayList<>();
    }
}
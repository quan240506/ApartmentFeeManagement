/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package manager;
import model.User;
import storage.XMLUtil;
import util.FilePath;

import java.util.ArrayList;
import java.util.List;

public class UserManager {

    private List<User> users;

    public UserManager() {
        users = XMLUtil.readFromXML(FilePath.USERS);

        if (users == null) {
            users = new ArrayList<>();
        }
    }

    // Lấy tất cả tài khoản
    public List<User> getAll() {
        return users;
    }

    // Thêm tài khoản
    public boolean insert(User user) {

        // Kiểm tra username trùng
        for (User u : users) {
            if (u.getUsername().equalsIgnoreCase(user.getUsername())) {
                return false;
            }
        }

        // Tăng ID tự động
        int maxId = 0;
        for (User u : users) {
            if (u.getId() > maxId) {
                maxId = u.getId();
            }
        }

        user.setId(maxId + 1);

        users.add(user);

        XMLUtil.writeToXML(FilePath.USERS, users);

        return true;
    }

    // Cập nhật
    public boolean update(User user) {

        for (int i = 0; i < users.size(); i++) {

            if (users.get(i).getId() == user.getId()) {

                users.set(i, user);

                XMLUtil.writeToXML(FilePath.USERS, users);

                return true;
            }

        }

        return false;
    }

    // Xóa
    public boolean delete(int id) {

        for (User u : users) {

            if (u.getId() == id) {

                users.remove(u);

                XMLUtil.writeToXML(FilePath.USERS, users);

                return true;
            }

        }

        return false;
    }

    // Đăng nhập
    public User login(String username, String password) {

        for (User u : users) {

            if (u.getUsername().equals(username)
                    && u.getPassword().equals(password)) {

                return u;
            }

        }

        return null;
    }
}

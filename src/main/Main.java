/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main;
import manager.UserManager;
import model.User;
import view.LoginForm;

public class Main {

    public static void main(String[] args) {
        UserManager userManager = new UserManager();

        if (userManager.getAll().isEmpty()) {
            userManager.insert(
                    new User(
                            0,
                            "Quản trị viên",
                            "admin",
                            "123456",
                            "Admin"
                    )
            );
        }

        javax.swing.SwingUtilities.invokeLater(() -> {
            new LoginForm().setVisible(true);
        });
    }
}
    

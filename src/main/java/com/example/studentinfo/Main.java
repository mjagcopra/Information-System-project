package com.example.studentinfo;

import com.example.studentinfo.controller.LoginController;
import com.example.studentinfo.controller.ForgotPasswordController;

public class Main {
    public static void main(String[] args) {
        LoginController loginController = new LoginController();
        ForgotPasswordController forgotController = new ForgotPasswordController();

        // Test login for both users
        System.out.println("Login mjolnir (correct): " + loginController.login("mjolnir", "123456")); // true
        System.out.println("Login jdnaic (correct): " + loginController.login("jdnaic", "abcdef")); // true

        // Test login failures
        System.out.println("Login mjolnir (wrong password): " + loginController.login("mjolnir", "wrong")); // false
        System.out.println("Login unknown user: " + loginController.login("unknown", "123456")); // false
        System.out.println("Login empty: " + loginController.login("", "")); // false

        // Test forgot password for both users
        System.out.println("Recover mjolnir: " + forgotController.recoverPassword("mjolnir")); // 123456
        System.out.println("Recover jdnaic: " + forgotController.recoverPassword("jdnaic")); // abcdef

        // Test forgot password failures
        System.out.println("Recover unknown: " + forgotController.recoverPassword("unknown")); // null
        System.out.println("Recover empty: " + forgotController.recoverPassword("")); // null
    }
}

package org.example;

import service.PasswordService;
import service.PasswordServiceImpl;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        PasswordService validator = new PasswordServiceImpl();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a password to validate: ");
        String password = scanner.nextLine();
        try {
            validator.validatePassword(password);
            System.out.println("Password is valid");
        } catch (Exception e) {
            System.out.println("validation failed: " + e.getMessage());
        }


    }
}
package org.example;

public class Admin extends User implements Access{

    public void displayRole(){
        System.out.println("Role: Admin");
    }

    public void checkAccess(){
        System.out.println("Access granted");
    }
}

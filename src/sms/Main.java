/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sms;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        SocietyService service = new SocietyService();

        while (true) {

            System.out.println("\n===== SOCIETY MANAGEMENT SYSTEM =====");

            System.out.println("1. Admin");
            System.out.println("2. Secretary Login");
            System.out.println("3. User Panel");
            System.out.println("4. Exit");

            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    adminMenu(sc, service);

                    break;

                case 2:

                    secretaryPanel(sc, service);

                    break;

                case 3:

                    userPanel(sc, service);

                    break;

                case 4:

                    System.exit(0);

                    break;

                default:

                    System.out.println("Invalid Choice");
            }
        }
    }

    // ================= ADMIN MENU =================

    public static void adminMenu(
            Scanner sc,
            SocietyService service) {

        while (true) {

            System.out.println("\n===== ADMIN MENU =====");

            System.out.println("1. Create Admin");
            System.out.println("2. Existing Admin Login");
            System.out.println("3. Back");

            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print(
                            "Create Username : ");

                    String username =
                            sc.nextLine();

                    System.out.print(
                            "Create Password : ");

                    String password =
                            sc.nextLine();

                    service.createAdmin(
                            username,
                            password);

                    break;

                case 2:

                    adminPanel(sc, service);

                    break;

                case 3:

                    return;

                default:

                    System.out.println(
                            "Invalid Choice");
            }
        }
    }

    // ================= ADMIN LOGIN + PANEL =================

    public static void adminPanel(
            Scanner sc,
            SocietyService service) {

        System.out.println(
                "\n===== ADMIN LOGIN =====");

        System.out.print("Username : ");
        String username = sc.nextLine();

        System.out.print("Password : ");
        String password = sc.nextLine();

        boolean login =
                service.adminLogin(
                        username,
                        password);

        if (!login) {

            System.out.println(
                    "Invalid Username or Password");

            return;
        }

        System.out.println(
                "\nLogin Successful");

        while (true) {

            System.out.println(
                    "\n===== ADMIN PANEL =====");

            System.out.println("1. Add User");
            System.out.println("2. View Users");
            System.out.println("3. Delete User");
            System.out.println("4. Update User");
            System.out.println("5. Add Secretary");
            System.out.println("6. View Secretaries");
            System.out.println("7. Logout");

            System.out.print(
                    "Enter Choice : ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    sc.nextLine();

                    System.out.print(
                            "Enter Name : ");

                    String name =
                            sc.nextLine();

                    System.out.print(
                            "Enter Email : ");

                    String email =
                            sc.nextLine();

                    System.out.print(
                            "Enter Mobile : ");

                    String mobile =
                            sc.nextLine();

                    User user =
                            new User(
                                    name,
                                    email,
                                    mobile);

                    service.addUser(user);

                    break;

                case 2:

                    service.viewUsers();

                    break;

                case 3:

                    System.out.print(
                            "Enter User ID : ");

                    int deleteId =
                            sc.nextInt();

                    service.deleteUser(
                            deleteId);

                    break;

                case 4:

                    System.out.print(
                            "Enter User ID : ");

                    int updateId =
                            sc.nextInt();

                    sc.nextLine();

                    System.out.print(
                            "Enter New Name : ");

                    String newName =
                            sc.nextLine();

                    System.out.print(
                            "Enter New Email : ");

                    String newEmail =
                            sc.nextLine();

                    System.out.print(
                            "Enter New Mobile : ");

                    String newMobile =
                            sc.nextLine();

                    service.updateUser(
                            updateId,
                            newName,
                            newEmail,
                            newMobile);

                    break;

                case 5:

                    sc.nextLine();

                    System.out.print(
                            "Enter Name : ");

                    String sName =
                            sc.nextLine();

                    System.out.print(
                            "Enter Email : ");

                    String sEmail =
                            sc.nextLine();

                    System.out.print(
                            "Enter Mobile : ");

                    String sMobile =
                            sc.nextLine();

                    System.out.print(
                            "Enter Password : ");

                    String sPassword =
                            sc.nextLine();

                    Secretary secretary =
                            new Secretary(
                                    sName,
                                    sEmail,
                                    sMobile,
                                    sPassword);

                    service.addSecretary(
                            secretary);

                    break;

                case 6:

                    service.viewSecretaries();

                    break;

                case 7:

                    return;

                default:

                    System.out.println(
                            "Invalid Choice");
            }
        }
    }

    // ================= SECRETARY PANEL =================

    public static void secretaryPanel(
            Scanner sc,
            SocietyService service) {

        System.out.println(
                "\n===== SECRETARY LOGIN =====");

        System.out.print("Email : ");
        String email = sc.nextLine();

        System.out.print("Password : ");
        String password = sc.nextLine();

        boolean login =
                service.secretaryLogin(
                        email,
                        password);

        if (!login) {

            System.out.println(
                    "Invalid Login");

            return;
        }

        while (true) {

            System.out.println(
                    "\n===== SECRETARY PANEL =====");

            System.out.println(
                    "1. Add Notice");

            System.out.println(
                    "2. View Notices");

            System.out.println(
                    "3. Logout");

            System.out.print(
                    "Enter Choice : ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print(
                            "Enter Notice Title : ");

                    String title =
                            sc.nextLine();

                    System.out.print(
                            "Enter Description : ");

                    String desc =
                            sc.nextLine();

                    Notice notice =
                            new Notice(
                                    title,
                                    desc);

                    service.addNotice(
                            notice);

                    break;

                case 2:

                    service.viewNotices();

                    break;

                case 3:

                    return;

                default:

                    System.out.println(
                            "Invalid Choice");
            }
        }
    }

    // ================= USER PANEL =================

    public static void userPanel(
            Scanner sc,
            SocietyService service) {

        while (true) {

            System.out.println(
                    "\n===== USER PANEL =====");

            System.out.println(
                    "1. View Notices");

            System.out.println(
                    "2. Logout");

            System.out.print(
                    "Enter Choice : ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    service.viewNotices();

                    break;

                case 2:

                    return;

                default:

                    System.out.println(
                            "Invalid Choice");
            }
        }
    }
}
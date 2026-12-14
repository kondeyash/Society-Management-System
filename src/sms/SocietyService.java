/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sms;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class SocietyService {

    Connection con;

    public SocietyService() {
        con = DBConnection.getConnection();
    }

    public void addUser(User user) {

        try {

            String sql
                    = "INSERT INTO users(name,email,mobile) VALUES(?,?,?)";

            PreparedStatement ps
                    = con.prepareStatement(sql);

            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getMobile());

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("User Added Successfully");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewUsers() {

        try {

            String sql = "SELECT * FROM users";

            PreparedStatement ps
                    = con.prepareStatement(sql);

            ResultSet rs
                    = ps.executeQuery();

            System.out.println("\n----- USER LIST -----");

            while (rs.next()) {

                System.out.println(
                        "ID : " + rs.getInt("id")
                        + " | Name : " + rs.getString("name")
                        + " | Email : " + rs.getString("email")
                        + " | Mobile : " + rs.getString("mobile")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteUser(int id) {

        try {

            String sql
                    = "DELETE FROM users WHERE id=?";

            PreparedStatement ps
                    = con.prepareStatement(sql);

            ps.setInt(1, id);

            int result
                    = ps.executeUpdate();

            if (result > 0) {

                System.out.println(
                        "User Deleted Successfully");
            } else {

                System.out.println(
                        "User Not Found");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void updateUser(int id, String name,
            String email,
            String mobile) {

        try {

            String sql
                    = "UPDATE users SET name=?, email=?, mobile=? WHERE id=?";

            PreparedStatement ps
                    = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, mobile);
            ps.setInt(4, id);

            int result = ps.executeUpdate();

            if (result > 0) {

                System.out.println(
                        "User Updated Successfully");
            } else {

                System.out.println(
                        "User Not Found");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public boolean adminLogin(String username,
            String password) {

        try {

            String sql
                    = "SELECT * FROM admin WHERE username=? AND password=?";

            PreparedStatement ps
                    = con.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs
                    = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    public void addSecretary(Secretary secretary) {

        try {

            String sql
                    = "INSERT INTO secretary(name,email,mobile,password) VALUES(?,?,?,?)";

            PreparedStatement ps
                    = con.prepareStatement(sql);

            ps.setString(1, secretary.getName());
            ps.setString(2, secretary.getEmail());
            ps.setString(3, secretary.getMobile());
            ps.setString(4, secretary.getPassword());

            int result
                    = ps.executeUpdate();

            if (result > 0) {

                System.out.println(
                        "Secretary Added Successfully");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void viewSecretaries() {

        try {

            String sql
                    = "SELECT * FROM secretary";

            PreparedStatement ps
                    = con.prepareStatement(sql);

            ResultSet rs
                    = ps.executeQuery();

            System.out.println(
                    "\n----- SECRETARY LIST -----");

            while (rs.next()) {

                System.out.println(
                        "ID : " + rs.getInt("id")
                        + " | Name : " + rs.getString("name")
                        + " | Email : " + rs.getString("email")
                        + " | Mobile : " + rs.getString("mobile")
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public boolean secretaryLogin(String email,
            String password) {

        try {

            String sql
                    = "SELECT * FROM secretary WHERE email=? AND password=?";

            PreparedStatement ps
                    = con.prepareStatement(sql);

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs
                    = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    public void addNotice(Notice notice) {

        try {

            String sql
                    = "INSERT INTO notice(title,description) VALUES(?,?)";

            PreparedStatement ps
                    = con.prepareStatement(sql);

            ps.setString(1,
                    notice.getTitle());

            ps.setString(2,
                    notice.getDescription());

            int result
                    = ps.executeUpdate();

            if (result > 0) {

                System.out.println(
                        "Notice Added Successfully");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void viewNotices() {

        try {

            String sql
                    = "SELECT * FROM notice";

            PreparedStatement ps
                    = con.prepareStatement(sql);

            ResultSet rs
                    = ps.executeQuery();

            System.out.println(
                    "\n----- NOTICE BOARD -----");

            while (rs.next()) {

                System.out.println(
                        "ID : " + rs.getInt("id"));

                System.out.println(
                        "Title : "
                        + rs.getString("title"));

                System.out.println(
                        "Description : "
                        + rs.getString("description"));

                System.out.println(
                        "---------------");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }



    public boolean userLogin(String email,
            String password) {

        try {

            String sql
                    = "SELECT * FROM users WHERE email=? AND password=?";

            PreparedStatement ps
                    = con.prepareStatement(sql);

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs
                    = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    public void createAdmin(String username,
            String password) {

        try {

            String sql
                    = "INSERT INTO admin(username,password) VALUES(?,?)";

            PreparedStatement ps
                    = con.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);

            int result
                    = ps.executeUpdate();

            if (result > 0) {

                System.out.println(
                        "Admin Account Created Successfully");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}

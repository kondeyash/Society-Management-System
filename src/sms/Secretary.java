/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sms;

public class Secretary extends User {

    private String password;

    public Secretary() {
    }

    public Secretary(String name,
                     String email,
                     String mobile,
                     String password) {

        super(name, email, mobile);

        this.password = password;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
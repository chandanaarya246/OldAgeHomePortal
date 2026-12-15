
package com.oldage.portal.model;

public class Volunteer {

    private int volunteerId;
    private String name;
    private String email;
    private String phone;
    private String password;
    private String skills;

    // Constructor
    public Volunteer(int volunteerId, String name, String email,
                     String phone, String password, String skills) {

        this.volunteerId = volunteerId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.password = password;
        this.skills = skills;
    }

    // Getters
    public int getVolunteerId() {
        return volunteerId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getPassword() {
        return password;
    }

    public String getSkills() {
        return skills;
    }
}

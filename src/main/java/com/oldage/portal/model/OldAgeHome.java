
package com.oldage.portal.model;

public class OldAgeHome {

    private int homeId;
    private String homeName;
    private String address;
    private String contactNumber;
    private String description;

    // Constructor
    public OldAgeHome(int homeId, String homeName, String address,
                      String contactNumber, String description) {

        this.homeId = homeId;
        this.homeName = homeName;
        this.address = address;
        this.contactNumber = contactNumber;
        this.description = description;
    }

    // Getters
    public int getHomeId() {
        return homeId;
    }

    public String getHomeName() {
        return homeName;
    }

    public String getAddress() {
        return address;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public String getDescription() {
        return description;
    }
}

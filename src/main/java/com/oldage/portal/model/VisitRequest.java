
package com.oldage.portal.model;

import java.sql.Date;
import java.sql.Time;

public class VisitRequest {

    private int requestId;
    private int volunteerId;
    private int homeId;
    private Date visitDate;
    private Time visitTime;
    private String activity;
    private String status;

    // Constructor
    public VisitRequest(int requestId, int volunteerId, int homeId,
                        Date visitDate, Time visitTime,
                        String activity, String status) {

        this.requestId = requestId;
        this.volunteerId = volunteerId;
        this.homeId = homeId;
        this.visitDate = visitDate;
        this.visitTime = visitTime;
        this.activity = activity;
        this.status = status;
    }

    // Getters
    public int getRequestId() {
        return requestId;
    }

    public int getVolunteerId() {
        return volunteerId;
    }

    public int getHomeId() {
        return homeId;
    }

    public Date getVisitDate() {
        return visitDate;
    }

    public Time getVisitTime() {
        return visitTime;
    }

    public String getActivity() {
        return activity;
    }

    public String getStatus() {
        return status;
    }
}

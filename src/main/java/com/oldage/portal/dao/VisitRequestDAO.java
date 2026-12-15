
package com.oldage.portal.dao;

import com.oldage.portal.model.VisitRequest;
import com.oldage.portal.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VisitRequestDAO {

    // Submit a visit request
    public boolean submitRequest(VisitRequest request) {

        String sql = "INSERT INTO visit_requests "
                   + "(volunteer_id, home_id, visit_date, visit_time, activity) "
                   + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, request.getVolunteerId());
            ps.setInt(2, request.getHomeId());
            ps.setDate(3, request.getVisitDate());
            ps.setTime(4, request.getVisitTime());
            ps.setString(5, request.getActivity());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Get all visit requests (Admin)
    public List<VisitRequest> getAllRequests() {

        List<VisitRequest> requests = new ArrayList<>();

        String sql = "SELECT * FROM visit_requests";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                requests.add(new VisitRequest(
                    rs.getInt("request_id"),
                    rs.getInt("volunteer_id"),
                    rs.getInt("home_id"),
                    rs.getDate("visit_date"),
                    rs.getTime("visit_time"),
                    rs.getString("activity"),
                    rs.getString("status")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return requests;
    }

    // Update request status (Admin)
    public boolean updateStatus(int requestId, String status) {

        String sql = "UPDATE visit_requests SET status = ? "
                   + "WHERE request_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, requestId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Get visit requests for a specific volunteer
    public List<VisitRequest> getRequestsByVolunteerId(int volunteerId) {

        List<VisitRequest> requests = new ArrayList<>();

        String sql = "SELECT * FROM visit_requests "
                   + "WHERE volunteer_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, volunteerId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    requests.add(new VisitRequest(
                        rs.getInt("request_id"),
                        rs.getInt("volunteer_id"),
                        rs.getInt("home_id"),
                        rs.getDate("visit_date"),
                        rs.getTime("visit_time"),
                        rs.getString("activity"),
                        rs.getString("status")
                    ));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return requests;
    }
}

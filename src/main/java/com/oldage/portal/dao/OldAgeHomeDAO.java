
package com.oldage.portal.dao;

import com.oldage.portal.model.OldAgeHome;
import com.oldage.portal.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OldAgeHomeDAO {

    // Get all old-age homes
    public List<OldAgeHome> getAllHomes() {

        List<OldAgeHome> homes = new ArrayList<>();

        String sql = "SELECT * FROM old_age_homes";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                OldAgeHome home = new OldAgeHome(
                    rs.getInt("home_id"),
                    rs.getString("home_name"),
                    rs.getString("address"),
                    rs.getString("contact_number"),
                    rs.getString("description")
                );

                homes.add(home);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return homes;
    }
}

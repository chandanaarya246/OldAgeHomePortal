
package com.oldage.portal.dao;

import com.oldage.portal.model.Volunteer;
import com.oldage.portal.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.security.SecureRandom;
import java.security.spec.KeySpec;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.util.Base64;

public class VolunteerDAO {

    private static final int ITERATIONS = 210000;
    private static final int KEY_LENGTH = 256;
    private static final int SALT_LENGTH = 16;

    private String hashPassword(String password) throws Exception {

        byte[] salt = new byte[SALT_LENGTH];
        new SecureRandom().nextBytes(salt);

        KeySpec spec = new PBEKeySpec(
            password.toCharArray(),
            salt,
            ITERATIONS,
            KEY_LENGTH
        );

        SecretKeyFactory factory =
            SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

        byte[] hash = factory.generateSecret(spec).getEncoded();

        return Base64.getEncoder().encodeToString(salt)
                + ":"
                + Base64.getEncoder().encodeToString(hash);
    }

    private boolean verifyPassword(
            String password, String storedPassword) throws Exception {

        String[] parts = storedPassword.split(":");

        if (parts.length != 2) {
            return false;
        }

        byte[] salt = Base64.getDecoder().decode(parts[0]);
        byte[] expectedHash = Base64.getDecoder().decode(parts[1]);

        KeySpec spec = new PBEKeySpec(
            password.toCharArray(),
            salt,
            ITERATIONS,
            KEY_LENGTH
        );

        SecretKeyFactory factory =
            SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

        byte[] actualHash = factory.generateSecret(spec).getEncoded();

        return java.security.MessageDigest.isEqual(
            expectedHash, actualHash
        );
    }

    // Register volunteer
    public boolean registerVolunteer(Volunteer volunteer) {

        String sql = "INSERT INTO volunteers "
                   + "(name, email, phone, password, skills) "
                   + "VALUES (?, ?, ?, ?, ?)";

        try {
            String hashedPassword =
                hashPassword(volunteer.getPassword());

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, volunteer.getName());
                ps.setString(2, volunteer.getEmail());
                ps.setString(3, volunteer.getPhone());
                ps.setString(4, hashedPassword);
                ps.setString(5, volunteer.getSkills());

                return ps.executeUpdate() > 0;
            }

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Login volunteer
    public Volunteer loginVolunteer(String email, String password) {

        String sql = "SELECT * FROM volunteers WHERE email = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    String storedPassword =
                        rs.getString("password");

                    if (storedPassword == null ||
                        !storedPassword.contains(":")) {
                        return null;
                    }

                    if (verifyPassword(password, storedPassword)) {

                        return new Volunteer(
                            rs.getInt("volunteer_id"),
                            rs.getString("name"),
                            rs.getString("email"),
                            rs.getString("phone"),
                            storedPassword,
                            rs.getString("skills")
                        );
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}

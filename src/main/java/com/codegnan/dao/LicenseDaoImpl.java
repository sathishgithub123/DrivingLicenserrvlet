package com.codegnan.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.codegnan.dto.License;
import com.codegnan.factories.ConnectionFactory;

public class LicenseDaoImpl implements LicenseDao {

    @Override
    public String save(License license) {
        String status = "failure";

        try {
            if (findById(license.getLicNo()) == null) {
                Connection con = ConnectionFactory.getConnection();
                PreparedStatement ps =
                    con.prepareStatement("INSERT INTO license VALUES (?,?,?,?,?)");

                ps.setInt(1, license.getLicNo());
                ps.setString(2, license.getHolderName());
                ps.setDate(3, license.getDob());
                ps.setString(4, license.getVehicleType());
                ps.setDate(5, license.getExpiryDate());

                if (ps.executeUpdate() == 1)
                    status = "success";

                con.close();
            } else {
                status = "existed";
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    @Override
    public License findById(int licNo) {
        License license = null;
        try {
            Connection con = ConnectionFactory.getConnection();
            PreparedStatement ps =
                con.prepareStatement("SELECT * FROM license WHERE lic_no=?");
            ps.setInt(1, licNo);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                license = new License(
                    rs.getInt("lic_no"),
                    rs.getString("holder_name"),
                    rs.getDate("dob"),
                    rs.getString("vehicle_type"),
                    rs.getDate("expiry_date")
                );
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return license;
    }

    @Override
    public List<License> findAll() {
        List<License> list = new ArrayList<>();
        try {
            Connection con = ConnectionFactory.getConnection();
            PreparedStatement ps =
                con.prepareStatement("SELECT * FROM license");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new License(
                    rs.getInt("lic_no"),
                    rs.getString("holder_name"),
                    rs.getDate("dob"),
                    rs.getString("vehicle_type"),
                    rs.getDate("expiry_date")
                ));
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public String update(License license) {
        String status = "failure";
        try {
            Connection con = ConnectionFactory.getConnection();
            PreparedStatement ps =
                con.prepareStatement(
                  "UPDATE license SET holder_name=?, dob=?, vehicle_type=?, expiry_date=? WHERE lic_no=?");

            ps.setString(1, license.getHolderName());
            ps.setDate(2, license.getDob());
            ps.setString(3, license.getVehicleType());
            ps.setDate(4, license.getExpiryDate());
            ps.setInt(5, license.getLicNo());

            if (ps.executeUpdate() == 1)
                status = "success";

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    @Override
    public String deleteById(int licNo) {
        String status = "failure";
        try {
            Connection con = ConnectionFactory.getConnection();
            PreparedStatement ps =
                con.prepareStatement("DELETE FROM license WHERE lic_no=?");
            ps.setInt(1, licNo);

            if (ps.executeUpdate() == 1)
                status = "success";

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }
}


package com.codegnan.dto;

import java.sql.Date;

public class License {

    private int licNo;
    private String holderName;
    private Date dob;
    private String vehicleType;
    private Date expiryDate;

    public License() {}

    public License(int licNo, String holderName, Date dob,
                   String vehicleType, Date expiryDate) {
        this.licNo = licNo;
        this.holderName = holderName;
        this.dob = dob;
        this.vehicleType = vehicleType;
        this.expiryDate = expiryDate;
    }

    public int getLicNo() { return licNo; }
    public void setLicNo(int licNo) { this.licNo = licNo; }

    public String getHolderName() { return holderName; }
    public void setHolderName(String holderName) { this.holderName = holderName; }

    public Date getDob() { return dob; }
    public void setDob(Date dob) { this.dob = dob; }

    public String getVehicleType() { return vehicleType; }
    public void setVehicleType(String vehicleType) { this.vehicleType = vehicleType; }

    public Date getExpiryDate() { return expiryDate; }
    public void setExpiryDate(Date expiryDate) { this.expiryDate = expiryDate; }
}

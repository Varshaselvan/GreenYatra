package com.greenyatra.app.db;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.annotation.NonNull;

@Entity(tableName = "users")
public class UserEntity {

    @PrimaryKey(autoGenerate = true)
    private long uid;

    @NonNull
    private String phone;            // primary identity

    private String name;
    private String village;
    private String houseAddress;
    private String pincode;
    private String country;
    private String state;
    private String additionalMobile;
    private String cropName;
    private double fieldArea;        // acres
    private String harvestMonths;
    private double latitude;
    private double longitude;
    private String language;

    public long getUid() { return uid; }
    public void setUid(long uid) { this.uid = uid; }

    @NonNull
    public String getPhone() { return phone; }
    public void setPhone(@NonNull String phone) { this.phone = phone; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getVillage() { return village; }
    public void setVillage(String village) { this.village = village; }

    public String getHouseAddress() { return houseAddress; }
    public void setHouseAddress(String houseAddress) { this.houseAddress = houseAddress; }

    public String getPincode() { return pincode; }
    public void setPincode(String pincode) { this.pincode = pincode; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getAdditionalMobile() { return additionalMobile; }
    public void setAdditionalMobile(String additionalMobile) { this.additionalMobile = additionalMobile; }

    public String getCropName() { return cropName; }
    public void setCropName(String cropName) { this.cropName = cropName; }

    public double getFieldArea() { return fieldArea; }
    public void setFieldArea(double fieldArea) { this.fieldArea = fieldArea; }

    public String getHarvestMonths() { return harvestMonths; }
    public void setHarvestMonths(String harvestMonths) { this.harvestMonths = harvestMonths; }

    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }

    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }

    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }
}

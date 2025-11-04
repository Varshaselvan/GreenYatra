package com.greenyatra.model;

import java.io.Serializable;

public class Crop implements Serializable {
    public String cropName;
    public float area;
    public String fieldLocation;
    public int cropPeriod; // months
    public String startMonth;
    public String endMonth;

    public Crop(String cropName, float area, String fieldLocation, int cropPeriod, String startMonth, String endMonth) {
        this.cropName = cropName;
        this.area = area;
        this.fieldLocation = fieldLocation;
        this.cropPeriod = cropPeriod;
        this.startMonth = startMonth;
        this.endMonth = endMonth;
    }
}

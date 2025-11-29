package com.example.ass1;

import java.io.Serializable;

public class Trip implements Serializable {
    private String name;
    private String destination;
    private String date;
    private boolean requiresAssessment;
    private String description;
    private boolean transportationIncluded;
    private boolean accommodationIncluded;

    public Trip(String name, String destination, String date, boolean requiresAssessment, String description, boolean transportationIncluded, boolean accommodationIncluded) {
        this.name = name;
        this.destination = destination;
        this.date = date;
        this.requiresAssessment = requiresAssessment;
        this.description = description;
        this.transportationIncluded = transportationIncluded;
        this.accommodationIncluded = accommodationIncluded;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public boolean isRequiresAssessment() {
        return requiresAssessment;
    }

    public void setRequiresAssessment(boolean requiresAssessment) {
        this.requiresAssessment = requiresAssessment;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isTransportationIncluded() {
        return transportationIncluded;
    }

    public void setTransportationIncluded(boolean transportationIncluded) {
        this.transportationIncluded = transportationIncluded;
    }

    public boolean isAccommodationIncluded() {
        return accommodationIncluded;
    }

    public void setAccommodationIncluded(boolean accommodationIncluded) {
        this.accommodationIncluded = accommodationIncluded;
    }
}

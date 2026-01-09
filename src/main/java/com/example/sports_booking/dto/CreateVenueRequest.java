package com.example.sports_booking.dto;

public class CreateVenueRequest {
    public String name;
    public String sportCode;

    public CreateVenueRequest(String name, String sportCode) {
        this.name = name;
        this.sportCode = sportCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSportCode() {
        return sportCode;
    }

    public void setSportCode(String sportCode) {
        this.sportCode = sportCode;
    }
}

package com.example.sports_booking.dto;

public class SportApiResponse {

    private String sport_code;
    private String sport_name;


    public String getSport_code() {
        return sport_code;
    }

    public void setSport_code(String sport_code) {
        this.sport_code = sport_code;
    }

    public String getSport_name() {
        return sport_name;
    }

    public void setSport_name(String sport_name) {
        this.sport_name = sport_name;
    }
}

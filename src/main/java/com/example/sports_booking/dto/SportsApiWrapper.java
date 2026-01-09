package com.example.sports_booking.dto;

import java.util.List;

public class SportsApiWrapper {

    private List<SportApiResponse> data;

    public List<SportApiResponse> getData() {
        return data;
    }

    public void setData(List<SportApiResponse> data) {
        this.data = data;
    }
}

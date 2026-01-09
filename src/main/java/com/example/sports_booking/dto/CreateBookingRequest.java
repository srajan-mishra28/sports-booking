package com.example.sports_booking.dto;

public class CreateBookingRequest {
    public Long slotId;

    public Long getSlotId() {
        return slotId;
    }

    public void setSlotId(Long slotId) {
        this.slotId = slotId;
    }

    public CreateBookingRequest(Long slotId) {
        this.slotId = slotId;
    }
}

package com.example.sports_booking;

import com.example.sports_booking.service.SportService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SportsBookingApplication implements CommandLineRunner {

    private final SportService sportService;

    public SportsBookingApplication(SportService sportService) {
        this.sportService = sportService;
    }

    public static void main(String[] args) {
        SpringApplication.run(SportsBookingApplication.class, args);
    }

    @Override
    public void run(String... args) {
        sportService.fetchAndStoreSports();
    }

}

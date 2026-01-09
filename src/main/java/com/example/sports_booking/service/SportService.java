package com.example.sports_booking.service;

import com.example.sports_booking.Entity.Sport;
import com.example.sports_booking.dto.SportApiResponse;
import com.example.sports_booking.dto.SportsApiWrapper;
import com.example.sports_booking.repository.SportRepository;
import jakarta.transaction.Transactional;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class SportService {

    private static final String SPORTS_API =
            "https://stapubox.com/sportslist/";

    private final SportRepository sportRepository;
    private final RestTemplate restTemplate;

    public SportService(SportRepository sportRepository) {
        this.sportRepository = sportRepository;
        this.restTemplate = new RestTemplate();
    }

    @Transactional
    public void fetchAndStoreSports() {

        ResponseEntity<SportsApiWrapper> response =
                restTemplate.getForEntity(
                        SPORTS_API,
                        SportsApiWrapper.class
                );

        SportsApiWrapper wrapper = response.getBody();
        if (wrapper == null || wrapper.getData() == null) {
            return;
        }

        for (SportApiResponse apiSport : wrapper.getData()) {

            boolean exists = sportRepository
                    .findBySportCode(apiSport.getSport_code())
                    .isPresent();

            if (!exists) {
                Sport sport = new Sport();
                sport.setSportCode(apiSport.getSport_code());
                sport.setSportName(apiSport.getSport_name());

                sportRepository.save(sport);
            }
        }

    }
}

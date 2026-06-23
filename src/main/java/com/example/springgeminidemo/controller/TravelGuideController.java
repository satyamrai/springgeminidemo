package com.example.springgeminidemo.controller;

import com.example.springgeminidemo.dto.TripDetails;
import com.example.springgeminidemo.service.TravelGuideService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("api/travel-guide")
public class TravelGuideController {
    private final TravelGuideService travelGuideService;

    public TravelGuideController(TravelGuideService travelGuideService) {
        this.travelGuideService = travelGuideService;
    }
    @GetMapping("/advice")
    public String getTravelAdvice(@RequestParam String userQuery) {
        return travelGuideService.getTravelAdvice(userQuery);
    }
    @GetMapping("/trip-details")
    public TripDetails getTripDetails(@RequestParam String message) {
        return travelGuideService.getTripDetails(message);
    }
    @GetMapping(value = "/streaming-advice")
    public Flux<String> getStreamingTravelAdvice(@RequestParam String message) {
        return travelGuideService.getStreamingTravelAdvice(message);
    }
}

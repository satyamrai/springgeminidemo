package com.example.springgeminidemo.dto;

import java.util.List;

public record TripDetails(String totalDays, String startDestination, List<PlanDetail> planDetails) {
}

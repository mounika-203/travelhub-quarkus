package com.travelhub.trip.dto;

public record TripResponse(
        Long id,
        String destination,
        String status
) {
}
package com.travelhub.trip.dto;

public record CreateTripRequest(
        String destination,
        String status
) {
}

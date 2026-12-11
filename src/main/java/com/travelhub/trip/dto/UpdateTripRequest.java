package com.travelhub.trip.dto;

public record UpdateTripRequest(
        String destination,
        String status
) {
}

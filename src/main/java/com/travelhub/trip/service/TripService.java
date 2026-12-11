package com.travelhub.trip.service;

import com.travelhub.trip.dto.CreateTripRequest;
import com.travelhub.trip.dto.TripResponse;
import com.travelhub.trip.dto.UpdateTripRequest;
import com.travelhub.trip.entity.TripEntity;
import com.travelhub.trip.repository.TripRepository;
import com.travelhub.trip.resource.TripResource;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class TripService {


    private final TripRepository tripRepository;

    @Inject
    public TripService(TripRepository tripRepository){
        this.tripRepository = tripRepository;
    }

    public List<TripResponse> getTrips(){
        return tripRepository.listAll().stream()
                        .map(trip -> new TripResponse(trip.getId(),
                                trip.getDestination(),trip.getStatus())).toList();
    }

    @Transactional
    public TripResponse createTrip(CreateTripRequest createTripRequest){

        TripEntity trip = new TripEntity(createTripRequest.destination(),createTripRequest.status());

        tripRepository.persistAndFlush(trip);

        return new TripResponse(trip.getId(), trip.getDestination(),trip.getStatus());
    }

    public Optional<TripResponse> getTripById(Long id) {

        return tripRepository.findByIdOptional(id)
                .map(trip -> new TripResponse(
                        trip.getId(),
                        trip.getDestination(),
                        trip.getStatus()
                ));
    }

    //Hibernate detects fields when changes are done using Dirty Checking and updates automatically.So, no need of persist after updating values

    @Transactional
    public Optional<TripResponse> updateTrip(Long id,UpdateTripRequest request) {

        return tripRepository.findByIdOptional(id)
                .map(trip -> {
                    trip.setDestination(request.destination());
                    trip.setStatus(request.status());
                    return new TripResponse(
                            trip.getId(),
                            trip.getDestination(),
                            trip.getStatus()
                    );
                });
    }

    @Transactional
    public boolean deleteTrip(Long id) {
        return tripRepository.deleteById(id);
    }


}

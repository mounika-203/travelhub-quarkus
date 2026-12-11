package com.travelhub.trip.repository;

import com.travelhub.trip.entity.TripEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class TripRepository implements PanacheRepository<TripEntity> {

}

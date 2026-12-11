package com.travelhub.trip.resource;

import com.travelhub.trip.dto.CreateTripRequest;
import com.travelhub.trip.dto.TripResponse;
import com.travelhub.trip.dto.UpdateTripRequest;
import com.travelhub.trip.service.TripService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;
import java.util.Optional;

@Path("/api/trips")
public class TripResource {

    public final TripService tripService;

    @Inject
    public TripResource(TripService tripService){
        this.tripService = tripService;
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<TripResponse> getTrips(){
        return tripService.getTrips();
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response createTrip(CreateTripRequest createTripRequest){
       TripResponse createdTrip = tripService.createTrip(createTripRequest);

       return Response.status(Response.Status.CREATED)
               .entity(createdTrip)
               .build();
    }

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getTripById(@PathParam("id") Long id) {

        Optional<TripResponse> trip = tripService.getTripById(id);

        if (trip.isPresent()) {
            return Response.ok(trip.get()).build();
        }
//        if (trip.isPresent()) {
//            return Response.status(Response.Status.OK)
//                    .entity(trip.get())
//                    .build();
//        }

        return Response.status(Response.Status.NOT_FOUND).build();
    }

    @PUT
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response updateTrip(
            @PathParam("id") Long id,
            UpdateTripRequest request) {

        Optional<TripResponse> updatedTrip =
                tripService.updateTrip(id, request);

        if (updatedTrip.isPresent()) {
            return Response.status(Response.Status.OK)
                    .entity(updatedTrip.get())
                    .build();
        }

        return Response.status(Response.Status.NOT_FOUND)
                .build();
    }

    @DELETE
    @Path("/{id}")
    public Response deleteTrip(@PathParam("id") Long id) {

        boolean deleted = tripService.deleteTrip(id);

        if (deleted) {
            return Response.status(Response.Status.NO_CONTENT)
                    .build();
        }

        return Response.status(Response.Status.NOT_FOUND)
                .build();
    }
}
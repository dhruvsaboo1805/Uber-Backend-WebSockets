package com.example.UberScket.client;

import com.example.Uber_Backend.RideAcceptanceRequest;
import com.example.Uber_Backend.RideAcceptanceResponse;
import com.example.Uber_Backend.RideNotificationServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class GrpcClient {
    @Value("${grpc.client.port:9090}")
    private int grpcClientPort;

    @Value("${grpc.client.host:localhost}")
    private String grpcClientHost;

    private ManagedChannel channel;
    private RideNotificationServiceGrpc.RideNotificationServiceBlockingStub rideNotificationStub;


    @PostConstruct
    public void init() {
        channel = ManagedChannelBuilder.forAddress(grpcClientHost, grpcClientPort)
                .usePlaintext()
                .build();

        rideNotificationStub = RideNotificationServiceGrpc.newBlockingStub(channel);
    }

    public boolean acceptRide(Integer driverId, Integer bookingId) {
        RideAcceptanceRequest request = RideAcceptanceRequest.newBuilder().setDriverId(String.valueOf(Long.parseLong(String.valueOf(driverId)))).setBookingId(String.valueOf(Long.parseLong(String.valueOf(bookingId)))).build();

        RideAcceptanceResponse response = rideNotificationStub.confirmRideAcceptance(request); // make the grpcCall

        return response.getSuccess();

    }
}

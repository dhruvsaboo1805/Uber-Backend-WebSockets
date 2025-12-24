package com.example.UberScket.services;

import com.example.Uber_Backend.RideNotificationRequest;
import com.example.Uber_Backend.RideNotificationResponse;
import com.example.Uber_Backend.RideNotificationServiceGrpc;
import com.example.UberScket.dto.RideRequestDTO;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RideNotificationServiceImpl extends RideNotificationServiceGrpc.RideNotificationServiceImplBase {
    private final SocketService socketService;

    @Override
    public void notifyDrivers(RideNotificationRequest request, StreamObserver<RideNotificationResponse> responseObserver) {
        RideRequestDTO rideRequestDTO = RideRequestDTO.builder()
                .pickupLatitude(request.getPickupLatitude())
                .pickupLongitude(request.getPickupLongitude())
                .bookingId((int) request.getBookingId())
                .driverIds(request.getDriverIdsList())
                .build();
        socketService.NotifyDrivers(rideRequestDTO);
        responseObserver.onNext(RideNotificationResponse.newBuilder().setSuccess(true).build());
        responseObserver.onCompleted();
    }
}

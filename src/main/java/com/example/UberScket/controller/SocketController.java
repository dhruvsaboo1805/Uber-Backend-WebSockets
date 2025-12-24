package com.example.UberScket.controller;

import com.example.UberScket.client.GrpcClient;
import com.example.UberScket.dto.RideRequestDTO;
import com.example.UberScket.dto.RideResponseDTO;
import com.example.UberScket.services.SocketService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
@Slf4j
public class SocketController {

//    private final SocketService socketService;
    private final GrpcClient grpcClient;

    @MessageMapping("/ride-acceptance")
    public void getRideAcceptance(RideResponseDTO rideResponseDTO) {
        try {
            boolean success = grpcClient.acceptRide((int) rideResponseDTO.getDriverId(), (int) rideResponseDTO.getBookingId());
            if (success) {
                log.info("Ride acceptance successful: driverId={}, bookingId={}",
                        rideResponseDTO.getDriverId(), rideResponseDTO.getBookingId());
            } else {
                log.error("Ride acceptance failed: driverId={}, bookingId={}",
                        rideResponseDTO.getDriverId(), rideResponseDTO.getBookingId());
            }
        } catch (Exception e) {
            log.error("Error processing ride acceptance: driverId={}, bookingId={}",
                    rideResponseDTO.getDriverId(), rideResponseDTO.getBookingId(), e);
        }
    }
}

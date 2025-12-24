package com.example.UberScket.services;

import com.example.UberScket.dto.DriverNotificationDTO;
import com.example.UberScket.dto.RideRequestDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class SocketService {
    private final SimpMessagingTemplate simpMessagingTemplate;

    public void NotifyDrivers(RideRequestDTO dto) {
        DriverNotificationDTO driverNotificationDTO = new DriverNotificationDTO().builder()
                .pickupLatitude(dto.getPickupLatitude())
                .pickupLongitude(dto.getPickupLongitude())
                .bookingId(dto.getBookingId())
                .build();

        for(long driverId : dto.getDriverIds()) {
            simpMessagingTemplate.convertAndSend("/topic/new-ride" , driverNotificationDTO);
        }

    }
}

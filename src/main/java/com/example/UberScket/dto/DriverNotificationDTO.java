package com.example.UberScket.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DriverNotificationDTO {
    private Double pickupLatitude;
    private Double pickupLongitude;
    private long bookingId;
}

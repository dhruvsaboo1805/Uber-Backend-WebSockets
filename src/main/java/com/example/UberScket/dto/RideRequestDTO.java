package com.example.UberScket.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RideRequestDTO {
    private Double pickupLatitude;
    private Double pickupLongitude;
    private long bookingId;
    List<Long> driverIds;
}

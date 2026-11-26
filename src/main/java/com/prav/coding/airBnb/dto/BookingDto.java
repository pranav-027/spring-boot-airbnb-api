package com.prav.coding.airBnb.dto;

import com.prav.coding.airBnb.entity.Guest;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Set;

@Data
@Builder
public class BookingDto {
    private Long id;

    private Set<Guest> guests;

    private Integer roomsCount;

    private LocalDateTime checkInDate;

    private LocalDateTime checkOutDate;

}

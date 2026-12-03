package com.prav.coding.airBnb.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class SearcHotelRequest {
    private String city;
    private LocalDate startDate;
    private LocalDate endDate;
    private Integer roomsCount;

    private Integer pageNumber = 1;
    private Integer pageSize = 10;
}

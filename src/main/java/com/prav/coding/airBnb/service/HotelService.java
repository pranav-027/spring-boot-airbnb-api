package com.prav.coding.airBnb.service;

import com.prav.coding.airBnb.dto.HotelDetailsDto;
import com.prav.coding.airBnb.dto.HotelDto;

public interface HotelService {

    HotelDto createHotel(HotelDto hotel);

    HotelDto getHotelById(Long hotelId);

    HotelDto updateHotel(Long hotelId, HotelDto hotelDto);

    Boolean deleteHotel(Long hotelId);

    void activateHotel(Long hotelId , boolean activate);

    HotelDetailsDto getHotelDetailsById(Long hotelId);
}

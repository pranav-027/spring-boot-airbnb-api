package com.prav.coding.airBnb.service.impl;

import com.prav.coding.airBnb.dto.HotelDto;
import com.prav.coding.airBnb.entity.Hotel;
import com.prav.coding.airBnb.exception.ResourceNotFoundException;
import com.prav.coding.airBnb.repository.HotelRepository;
import com.prav.coding.airBnb.service.HotelService;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class HotelServiceImpl implements HotelService {

    private final HotelRepository hotelRepository;
    private final ModelMapper modelMapper;

    public HotelServiceImpl(HotelRepository hotelRepository, ModelMapper modelMapper) {
        this.hotelRepository = hotelRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public HotelDto createHotel(HotelDto hotel) {
        log.info("Creating hotel with name: {}", hotel.getName());
        Hotel newHotel = modelMapper.map(hotel, Hotel.class);
        newHotel.setActive(false);
        hotelRepository.save(newHotel);
        return modelMapper.map(newHotel, HotelDto.class);
    }

    @Override
    public HotelDto getHotelById(Long hotelId) {
        return hotelRepository.findById(hotelId)
                .map(hotel -> modelMapper.map(hotel, HotelDto.class))
                .orElseThrow(() -> new ResourceNotFoundException("Hotel not found with id:" + hotelId ));
    }

    @Override
    public HotelDto updateHotel(Long hotelId, HotelDto hotelDto) {
        log.info("Updating hotel with id: {}", hotelId);
        Hotel hotel = hotelRepository.findById(hotelId).orElseThrow(() -> new ResourceNotFoundException("Hotel not found with id:" + hotelId ));
        modelMapper.map(hotelDto, hotel);
        hotel.setId(hotelId);
        return modelMapper.map(hotelRepository.save(hotel), HotelDto.class);
    }

    @Override
    public Boolean deleteHotel(Long hotelId) {
       if (!hotelRepository.existsById(hotelId)) {
           throw new ResourceNotFoundException("Hotel not found with id:" + hotelId);
       }

       //TODO : update inventory

       hotelRepository.deleteById(hotelId);
       return true;
    }

    @Override
    public void activateHotel(Long hotelId) {
        Hotel hotel = hotelRepository.findById(hotelId).orElseThrow(() -> new ResourceNotFoundException("Hotel not found with id:" + hotelId ));
        hotel.setActive(true);
        hotelRepository.save(hotel);
    }

}

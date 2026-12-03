package com.prav.coding.airBnb.service.impl;

import com.prav.coding.airBnb.dto.HotelDetailsDto;
import com.prav.coding.airBnb.dto.HotelDto;
import com.prav.coding.airBnb.dto.RoomDto;
import com.prav.coding.airBnb.entity.Hotel;
import com.prav.coding.airBnb.entity.Room;
import com.prav.coding.airBnb.exception.ResourceNotFoundException;
import com.prav.coding.airBnb.repository.HotelRepository;
import com.prav.coding.airBnb.repository.RoomRepository;
import com.prav.coding.airBnb.service.HotelService;
import com.prav.coding.airBnb.service.InventoryService;
import com.prav.coding.airBnb.service.RoomService;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class HotelServiceImpl implements HotelService {

    private final HotelRepository hotelRepository;
    private final RoomRepository roomRepository;
    private final ModelMapper modelMapper;
    private final InventoryService inventoryService;

    public HotelServiceImpl(HotelRepository hotelRepository, RoomRepository roomRepository, ModelMapper modelMapper, InventoryService inventoryService, RoomService roomService) {
        this.hotelRepository = hotelRepository;
        this.roomRepository = roomRepository;
        this.modelMapper = modelMapper;
        this.inventoryService = inventoryService;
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
    @Transactional
    public Boolean deleteHotel(Long hotelId) {
       Hotel hotel = hotelRepository.findById(hotelId)
               .orElseThrow(() -> new ResourceNotFoundException("Hotel not found with id:" + hotelId));

       List<Room> rooms = roomRepository.findByHotelId(hotelId);
       for (Room room : rooms) {
           inventoryService.deleteInventoryOfRoom(room);
           roomRepository.delete(room);
       }
       hotelRepository.delete(hotel);
       return true;
    }

    @Override
    @Transactional
    public void activateHotel(Long hotelId, boolean activate) {
        Hotel hotel = hotelRepository.findById(hotelId).orElseThrow(() -> new ResourceNotFoundException("Hotel not found with id:" + hotelId ));
        hotel.setActive(activate);

        List<Room> rooms = roomRepository.findByHotelId(hotelId);

        if (activate) {
            rooms.forEach(inventoryService::initializeRoomForAYear);
        } else {
            rooms.forEach(inventoryService::deleteFutureInventory);
        }

        hotelRepository.save(hotel);
    }

    @Override
    public HotelDetailsDto getHotelDetailsById(Long hotelId) {
        HotelDto hotel = this.getHotelById(hotelId);

        List<RoomDto> rooms = roomRepository.findByHotelId(hotelId)
                .stream()
                .map(room -> modelMapper.map(room, RoomDto.class))
                .toList();

        return HotelDetailsDto.builder()
                .hotel(hotel)
                .rooms(rooms)
                .build();
    }

}

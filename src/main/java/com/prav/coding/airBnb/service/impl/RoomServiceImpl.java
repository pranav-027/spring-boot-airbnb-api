package com.prav.coding.airBnb.service.impl;

import com.prav.coding.airBnb.dto.RoomDto;
import com.prav.coding.airBnb.entity.Hotel;
import com.prav.coding.airBnb.entity.Room;
import com.prav.coding.airBnb.exception.ResourceNotFoundException;
import com.prav.coding.airBnb.repository.HotelRepository;
import com.prav.coding.airBnb.repository.RoomRepository;
import com.prav.coding.airBnb.service.RoomService;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

@Service
@Slf4j
public class RoomServiceImpl implements RoomService {

    private final RoomRepository roomRepository;
    private final HotelRepository hotelRepository;
    private final ModelMapper modelMapper;


    public RoomServiceImpl(RoomRepository roomRepository, ObjectMapper objectMapper, HotelRepository hotelRepository, ModelMapper modelMapper) {
        this.roomRepository = roomRepository;
        this.hotelRepository = hotelRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public RoomDto createRoom(Long hotelId, RoomDto roomDto) {
        log.info("Creating a new room");
        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(() -> new ResourceNotFoundException("Hotel not found with id:" + hotelId ));
        Room room = modelMapper.map(roomDto, Room.class);
        room.setHotel(hotel);

        // TODO: Create inventory with room creation provided hotel is active

        return modelMapper.map(roomRepository.save(room), RoomDto.class);
    }

    @Override
    public List<RoomDto> getAllRoomsInHotel(Long hotelId) {
        log.info("Fetching all rooms for hotelId: {}",hotelId);
        List<Room> rooms = roomRepository.findByHotelId(hotelId);
        return rooms.stream()
                .map(room -> modelMapper.map(room, RoomDto.class))
                .toList();
    }

    @Override
    public RoomDto getRoomById(Long roomId) {
        Room room =  roomRepository.findById(roomId).orElseThrow(() -> new ResourceNotFoundException("Room with Id: " + roomId + " not Found"));
        return modelMapper.map(room, RoomDto.class);

    }

    @Override
    public RoomDto updateRoom(Long roomId, RoomDto roomDto) {
        Room room =  roomRepository.findById(roomId).orElseThrow(() -> new ResourceNotFoundException("Room with Id: " + roomId + " not Found"));
        modelMapper.map(roomDto, room);
        room.setId(roomId);
        return modelMapper.map(roomRepository.save(room), RoomDto.class);
    }

    @Override
    public Boolean deleteRoomById(Long roomId) {
        if (!roomRepository.existsById(roomId)) {
            throw new ResourceNotFoundException("Room with Id: " + roomId + " not Found");
        }
        roomRepository.deleteById(roomId);

        //TODO: delete inventory
        return true;
    }
}

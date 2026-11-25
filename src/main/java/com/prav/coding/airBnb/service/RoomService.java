package com.prav.coding.airBnb.service;

import com.prav.coding.airBnb.dto.RoomDto;

import java.util.List;

public interface RoomService {
    RoomDto createRoom(Long hotelId, RoomDto roomDto);
    List<RoomDto> getAllRoomsInHotel(Long hotelId);
    RoomDto getRoomById(Long roomId);
    RoomDto updateRoom(Long roomId, RoomDto roomDto);
    Boolean deleteRoomById(Long roomId);
}

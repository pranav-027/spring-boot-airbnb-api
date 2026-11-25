package com.prav.coding.airBnb.controller.admin;

import com.prav.coding.airBnb.dto.RoomDto;
import com.prav.coding.airBnb.factory.RestResponseFactory;
import com.prav.coding.airBnb.service.RoomService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/admin/hotels/{hotelId}/rooms")
public class AdminRoomController {

    private final RoomService roomService;

    public AdminRoomController(RoomService roomService) {
        this.roomService = roomService;
    }

    @PostMapping
    public ResponseEntity<RoomDto> createNewRoom(@PathVariable Long hotelId,
                                                 @RequestBody RoomDto roomDto) {
        return RestResponseFactory.buildCreatedResponse(roomService.createRoom(hotelId, roomDto));
    }

    @GetMapping
    public ResponseEntity<List<RoomDto>> getAllRoomsByHotel(@PathVariable Long hotelId){
        return RestResponseFactory.buildOkResponse(roomService.getAllRoomsInHotel(hotelId));
    }


    @GetMapping("/{roomId}")
    public ResponseEntity<RoomDto> getRoomById(@PathVariable Long hotelId, @PathVariable Long roomId){
        return RestResponseFactory.buildOkResponse(roomService.getRoomById(roomId));
    }

    @DeleteMapping("/{roomId}")
    public ResponseEntity<Void> deleteRoom(@PathVariable Long roomId, @PathVariable String hotelId) {
        roomService.deleteRoomById(roomId);
        return RestResponseFactory.buildSuccessNoContent();
    }

    @PutMapping("/{roomId}")
    public ResponseEntity<RoomDto> updateRoom(@PathVariable String hotelId,
                                              @PathVariable Long roomId,
                                              @RequestBody RoomDto roomDto){
        return RestResponseFactory.buildOkResponse(roomService.updateRoom(roomId, roomDto));
    }

}

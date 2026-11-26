package com.prav.coding.airBnb.controller.admin;

import com.prav.coding.airBnb.dto.HotelDto;
import com.prav.coding.airBnb.factory.RestResponseFactory;
import com.prav.coding.airBnb.service.HotelService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin/hotels")
public class AdminHotelController {

    private final HotelService hotelService;

    public AdminHotelController(HotelService hotelService) {
        this.hotelService = hotelService;
    }

    @PostMapping
    public ResponseEntity<HotelDto> createHotel(@RequestBody HotelDto hotelDto) {
        return RestResponseFactory.buildCreatedResponse(hotelService.createHotel(hotelDto));
    }

    @GetMapping("/{hotelId}")
    public ResponseEntity<HotelDto> getHotelById(@PathVariable Long hotelId){
        return RestResponseFactory.buildOkResponse(hotelService.getHotelById(hotelId));
    }

    @PutMapping("/{hotelId}")
    public ResponseEntity<HotelDto> updateHotel(@PathVariable Long hotelId, @RequestBody HotelDto hotelDto){
        return RestResponseFactory.buildOkResponse(hotelService.updateHotel(hotelId, hotelDto));
    }

    @DeleteMapping("/{hotelId}")
    public ResponseEntity<Void> deleteHotel(@PathVariable Long hotelId) {
        if (hotelService.deleteHotel(hotelId)) {
            return RestResponseFactory.buildSuccessNoContent();
        }
        return ResponseEntity.notFound().build();
    }

    @PatchMapping("/{hotelId}/activate")
    public ResponseEntity<Void> activateHotel(@PathVariable Long hotelId, @RequestParam(required = false, defaultValue = "true") boolean activate) {
        hotelService.activateHotel(hotelId, activate);
        return RestResponseFactory.buildSuccessNoContent();
    }
}

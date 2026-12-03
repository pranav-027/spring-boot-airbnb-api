package com.prav.coding.airBnb.controller.guest;

import com.prav.coding.airBnb.dto.HotelDetailsDto;
import com.prav.coding.airBnb.dto.SearcHotelRequest;
import com.prav.coding.airBnb.dto.SearchHotelResponse;
import com.prav.coding.airBnb.factory.RestResponseFactory;
import com.prav.coding.airBnb.service.HotelService;
import com.prav.coding.airBnb.service.InventoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/hotels")
public class HotelBrowseController {

    private final InventoryService inventoryService;
    private final HotelService hotelService;

    public HotelBrowseController(InventoryService inventoryService, HotelService hotelService) {
        this.inventoryService = inventoryService;
        this.hotelService = hotelService;
    }

    @PostMapping("/search")
    public ResponseEntity<SearchHotelResponse> searchHotels(@RequestBody SearcHotelRequest searcHotelRequest){
        SearchHotelResponse response = inventoryService.searchHotels(searcHotelRequest);

        return RestResponseFactory.buildOkResponse(response);

    }

    @GetMapping("/{hotelId}")
    public ResponseEntity<HotelDetailsDto> getHotelDetails(@PathVariable Long hotelId) {
        HotelDetailsDto hotelDetails = hotelService.getHotelDetailsById(hotelId);
        return RestResponseFactory.buildOkResponse(hotelDetails);
    }

}

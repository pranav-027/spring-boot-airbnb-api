package com.prav.coding.airBnb.service;

import com.prav.coding.airBnb.dto.SearcHotelRequest;
import com.prav.coding.airBnb.dto.SearchHotelResponse;
import com.prav.coding.airBnb.entity.Room;

public interface InventoryService {

    void initializeRoomForAYear(Room room);

    void deleteFutureInventory(Room room);

    void deleteInventoryOfRoom(Room room);

    SearchHotelResponse searchHotels(SearcHotelRequest searcHotelRequest);
}

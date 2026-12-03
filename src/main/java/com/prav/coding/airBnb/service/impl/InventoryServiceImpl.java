package com.prav.coding.airBnb.service.impl;

import com.prav.coding.airBnb.dto.HotelDto;
import com.prav.coding.airBnb.dto.SearcHotelRequest;
import com.prav.coding.airBnb.dto.SearchHotelResponse;
import com.prav.coding.airBnb.entity.Hotel;
import com.prav.coding.airBnb.entity.Inventory;
import com.prav.coding.airBnb.entity.Room;
import com.prav.coding.airBnb.repository.InventoryRepository;
import com.prav.coding.airBnb.service.InventoryService;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Slf4j
public class InventoryServiceImpl implements InventoryService {

    private final InventoryRepository inventoryRepository;
    private final ModelMapper modelMapper;

    public InventoryServiceImpl(InventoryRepository inventoryRepository, ModelMapper modelMapper) {
        this.inventoryRepository = inventoryRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    @Transactional
    public void initializeRoomForAYear(Room room) {
        LocalDate today = LocalDate.now();
        LocalDate endDate = today.plusYears(1);

        Set<LocalDate> existingDates = inventoryRepository
                .findByRoomIdAndDateBetween(room.getId(), today, endDate)
                .stream()
                .map(Inventory::getDate)
                .collect(Collectors.toSet());


        List<Inventory> inventories = new ArrayList<>();
        for (LocalDate d = today; !d.isAfter(endDate); d = d.plusDays(1)) {
            if (!existingDates.contains(d)) {
                inventories.add(
                        Inventory.builder()
                                .hotel(room.getHotel())
                                .room(room)
                                .bookedCount(0)
                                .city(room.getHotel().getCity())
                                .date(d)
                                .price(room.getBasePrice())
                                .surgeFactor(BigDecimal.ONE)
                                .totalCount(room.getTotalCount())
                                .closed(false)
                                .build()
                );
            }
        }

        inventoryRepository.saveAll(inventories);

    }

    @Override
    @Transactional
    public void deleteFutureInventory(Room room) {
        LocalDate today = LocalDate.now();
        inventoryRepository.deleteByRoomAndDateAfter(room, today);
    }

    @Override
    @Transactional
    public void deleteInventoryOfRoom(Room room) {
        inventoryRepository.deleteByRoom(room);
    }

    @Override
    public SearchHotelResponse searchHotels(SearcHotelRequest searcHotelRequest) {
        Pageable pageable = PageRequest.of(searcHotelRequest.getPageNumber() - 1, searcHotelRequest.getPageSize());
        Page<Hotel> hotels = inventoryRepository.finalHotelsWithAvailableInventory(
                searcHotelRequest.getCity(),
                searcHotelRequest.getStartDate(),
                searcHotelRequest.getEndDate(),
                searcHotelRequest.getRoomsCount(),
                searcHotelRequest.getEndDate().toEpochDay() - searcHotelRequest.getStartDate().toEpochDay() + 1,
                pageable
        );

        List<HotelDto> hotelContent = hotels.getContent()
                .stream()
                .map(hotel -> modelMapper.map(hotel, HotelDto.class))
                .toList();

        return SearchHotelResponse.builder()
                .content(hotelContent)
                .pageNumber(searcHotelRequest.getPageNumber())
                .totalMatches(hotels.getTotalElements())
                .totalPages(hotels.getTotalPages())
                .pageSize(searcHotelRequest.getPageSize())
                .build();

    }
}

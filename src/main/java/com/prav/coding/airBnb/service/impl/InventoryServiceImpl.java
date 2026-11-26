package com.prav.coding.airBnb.service.impl;

import com.prav.coding.airBnb.entity.Inventory;
import com.prav.coding.airBnb.entity.Room;
import com.prav.coding.airBnb.repository.InventoryRepository;
import com.prav.coding.airBnb.service.InventoryService;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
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

    public InventoryServiceImpl(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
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


}

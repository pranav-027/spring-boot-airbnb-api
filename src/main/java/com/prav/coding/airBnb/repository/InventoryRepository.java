package com.prav.coding.airBnb.repository;

import com.prav.coding.airBnb.entity.Hotel;
import com.prav.coding.airBnb.entity.Inventory;
import com.prav.coding.airBnb.entity.Room;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface InventoryRepository extends JpaRepository<Inventory, Long> {

    List<Inventory> findByRoomIdAndDateBetween(Long room_id, LocalDate startDate, LocalDate endDate);


    @Query("""
    SELECT DISTINCT i.hotel FROM Inventory i
    WHERE i.city = :city
        AND i.date BETWEEN :startDate AND :endDate
        AND i.closed = false
        AND (i.totalCount - i.bookedCount) >= :minAvailableRooms
    GROUP BY i.hotel, i.room
    HAVING COUNT(i.date) = :dateCount
    """)
    Page<Hotel> finalHotelsWithAvailableInventory(
            String city, LocalDate startDate, LocalDate endDate, int minAvailableRooms, Long dateCount, Pageable pageable
    );

    @Modifying
    void deleteByRoomAndDateAfter(Room room, LocalDate startDate);

    @Modifying
    void deleteByRoom(Room room);

    LocalDate hotel(Hotel hotel);
}

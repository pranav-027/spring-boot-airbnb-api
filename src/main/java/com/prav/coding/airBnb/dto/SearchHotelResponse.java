package com.prav.coding.airBnb.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SearchHotelResponse {

    private Long totalMatches;
    private Integer pageSize;
    private Integer totalPages;
    private Integer pageNumber;
    private List<HotelDto> content;

}

package com.prav.coding.airBnb.entity.converter;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;

@Converter
public class StringListConverter implements AttributeConverter<List<String>, String> {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    @Override
    public String convertToDatabaseColumn(List<String> list) {
            return list == null ? null : MAPPER.writeValueAsString(list);
    }

    @Override
    public List<String> convertToEntityAttribute(String json) {
        return json == null ? new ArrayList<>() : MAPPER.readValue(json, new TypeReference<>() {});
    }
}
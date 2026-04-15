package com.geli.warehouse_management.utility;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class BasicUtil {
    private static final ObjectMapper objectMapper = new ObjectMapper();

    public static <T> String objectToJson(Object obj, Class<T> clazz) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            T converted = mapper.convertValue(obj, clazz);
            return mapper.writeValueAsString(converted);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static String toJsonString(Object obj) {
        try {
            return objectMapper.writeValueAsString(obj);
        } catch (Exception e) {
            throw new RuntimeException("Failed to convert to JSON", e);
        }
    }

    public static <T> T mapToDto(Object obj, Class<T> clazz) {
        return objectMapper.convertValue(obj, clazz);
    }

    public static String toPrettyJson(Object obj) {
        try {
            return objectMapper
                    .writerWithDefaultPrettyPrinter()
                    .writeValueAsString(obj);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

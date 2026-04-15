package com.geli.warehouse_management.utility;

import com.geli.warehouse_management.dto.general.GeneralResponseOAS;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class ResponseUtil {
    public static <T> ResponseEntity<GeneralResponseOAS<T>> success(T data) {
        return ResponseEntity.ok(
                new GeneralResponseOAS<>(2000, "Success", data)
        );
    }

    public static <T> ResponseEntity<GeneralResponseOAS<T>> success() {
        return ResponseEntity.ok(
                new GeneralResponseOAS<>(2000, "Success", null)
        );
    }

    public static <T> ResponseEntity<GeneralResponseOAS<T>> success(String message, T data) {
        return ResponseEntity.ok(
                new GeneralResponseOAS<>(2000, message, data)
        );
    }

    public static <T> ResponseEntity<GeneralResponseOAS<T>> error(String message) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new GeneralResponseOAS<>(5000, message, null));
    }

    public static <T> ResponseEntity<GeneralResponseOAS<T>> error(Integer code, String message, HttpStatus status) {
        return ResponseEntity.status(status)
                .body(new GeneralResponseOAS<>(code, message, null));
    }
}

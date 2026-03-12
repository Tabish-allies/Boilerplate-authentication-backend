package com.tabish.staycrew.util;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;
import java.util.List;

public final class ResponseBuilder {

        // Success for List
        public static <T> ResponseEntity<GlobalResponseBo<List<T>>> success(
                        String message, List<T> data, HttpStatus status) {

                return ResponseEntity.status(status)
                                .body(GlobalResponseBo.<List<T>>builder()
                                                .success(true)
                                                .statusCode(status.value())
                                                .message(message)
                                                .data(data)
                                                .error(null)
                                                .timestamp(LocalDateTime.now())
                                                .build());
        }

        // Success for single object
        public static <T> ResponseEntity<GlobalResponseBo<T>> success(
                        String message, T data, HttpStatus status) {

                return ResponseEntity.status(status)
                                .body(GlobalResponseBo.<T>builder()
                                                .success(true)
                                                .statusCode(status.value())
                                                .message(message)
                                                .data(data)
                                                .error(null)
                                                .timestamp(LocalDateTime.now())
                                                .build());
        }

        public static <T> ResponseEntity<GlobalResponseBo<T>> error(
                        String message, String errorCode, String path, HttpStatus status) {

                ErrorBo error = ErrorBo.builder()
                                .statusCode(status.value())
                                .errorCode(errorCode)
                                .errorMessage(message)
                                .path(path)
                                .timestamp(LocalDateTime.now())
                                .build();

                return ResponseEntity.status(status)
                                .body(GlobalResponseBo.<T>builder()
                                                .success(false)
                                                .statusCode(status.value())
                                                .message(message)
                                                .data(null)
                                                .error(error)
                                                .timestamp(LocalDateTime.now())
                                                .build());
        }
}

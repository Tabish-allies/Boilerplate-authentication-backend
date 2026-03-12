package com.tabish.staycrew.util;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GlobalResponseBo<T> {
    private boolean success;
    private int statusCode;
    private String message;
    private T data;
    private ErrorBo error;
    private LocalDateTime timestamp;

}

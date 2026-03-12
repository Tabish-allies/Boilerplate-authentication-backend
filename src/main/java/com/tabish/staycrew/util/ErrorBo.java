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
public class ErrorBo {
    private int statusCode;
    private String errorCode;
    private String errorMessage;
    private String path;
    private LocalDateTime timestamp;
}

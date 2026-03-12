package com.tabish.staycrew.exception;

public enum ApiErrorCode {


    INVALID_OTP,
    OTP_EXPIRED,
    OTP_NOT_FOUND,


    USER_NOT_FOUND,
    EMAIL_ALREADY_EXISTS,


    UNAUTHORIZED,
    ACCESS_DENIED,
    TOKEN_EXPIRED,
    INVALID_TOKEN,


    BAD_REQUEST,
    VALIDATION_FAILED,

    INTERNAL_SERVER_ERROR
}

package com.app.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.ErrorResponseException;

/**
 * リクエストが不正な場合の例外（400）
 */
public class BadRequestException extends ErrorResponseException {
    public BadRequestException() {
        super(HttpStatus.BAD_REQUEST);
    }
}

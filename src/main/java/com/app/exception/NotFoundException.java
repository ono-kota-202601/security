package com.app.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.ErrorResponseException;

/**
 * リソースが見つからない場合の例外（404）
 */
public class NotFoundException extends ErrorResponseException {
    public NotFoundException() {
        super(HttpStatus.NOT_FOUND);
    }
}

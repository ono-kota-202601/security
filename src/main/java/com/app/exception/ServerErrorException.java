package com.app.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.ErrorResponseException;

/**
 * サーバー側でエラーが起こった際の例外（500）
 */
public class ServerErrorException extends ErrorResponseException {
    public ServerErrorException() {
        super(HttpStatus.INTERNAL_SERVER_ERROR);
    }
}

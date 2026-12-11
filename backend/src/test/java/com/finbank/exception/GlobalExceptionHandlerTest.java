package com.finbank.exception;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ResponseStatus;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GlobalExceptionHandlerTest {
    @Test
    void reportsMalformedJsonAsBadRequest() throws NoSuchMethodException {
        GlobalExceptionHandler handler = new GlobalExceptionHandler();

        assertEquals(
                "Request body must contain valid JSON",
                handler.handleUnreadableRequest((HttpMessageNotReadableException) null).get("message"));
        assertEquals(
                HttpStatus.BAD_REQUEST,
                GlobalExceptionHandler.class
                        .getMethod("handleUnreadableRequest", HttpMessageNotReadableException.class)
                        .getAnnotation(ResponseStatus.class)
                        .value());
    }
}

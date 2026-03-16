package com.rookies5.myspringbootlab.exception;

import org.springframework.http.HttpStatus;

// 실습2-2 비즈니스 예외 클래스
public class BusinessException extends RuntimeException {

    private final HttpStatus status;

    public BusinessException(String message, HttpStatus status) {
        super(message);
        this.status = status;
    }

    public HttpStatus getStatus() {
        return status;
    }
}

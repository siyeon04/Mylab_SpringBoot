package com.rookies5.myspringbootlab.exception;

import org.springframework.http.HttpStatus;

// 실습2-4 BusinessException (ErrorCode 사용 버전)

public class BusinessException extends RuntimeException {

    private final HttpStatus status;

    // 기존 방식 (직접 메시지 + 상태코드)
    public BusinessException(String message, HttpStatus status) {
        super(message);
        this.status = status;
    }

    // ErrorCode 사용 방식
    public BusinessException(ErrorCode errorCode) {
        super(errorCode.getMessage());
        this.status = errorCode.getStatus();
    }

    // ErrorCode + 추가 정보
    public BusinessException(ErrorCode errorCode, String detail) {
        super(errorCode.getMessage() + " : " + detail);
        this.status = errorCode.getStatus();
    }

    public HttpStatus getStatus() {
        return status;
    }
}

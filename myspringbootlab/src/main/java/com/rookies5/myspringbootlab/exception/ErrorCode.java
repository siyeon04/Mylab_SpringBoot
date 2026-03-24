package com.rookies5.myspringbootlab.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

// 실습2-4 ErrorCode 열거형

@Getter
public enum ErrorCode {

    // Book 관련
    BOOK_NOT_FOUND("해당 도서를 찾을 수 없습니다.", HttpStatus.NOT_FOUND),
    ISBN_DUPLICATE("이미 사용 중인 ISBN입니다.", HttpStatus.CONFLICT),

    // 공통
    INVALID_INPUT("잘못된 입력값입니다.", HttpStatus.BAD_REQUEST);

    private final String message;
    private final HttpStatus status;

    ErrorCode(String message, HttpStatus status) {
        this.message = message;
        this.status = status;
    }
}

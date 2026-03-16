package com.rookies5.myspringbootlab.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

// 실습2-2 전역 예외 처리 Advice
@RestControllerAdvice
public class DefaultExceptionAdvice {

    // BusinessException 발생 시 처리 → ErrorObject JSON으로 응답
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErrorObject> handleBusinessException(BusinessException ex) {

        ErrorObject errorObject = new ErrorObject(
                ex.getStatus().value(),
                ex.getMessage(),
                LocalDateTime.now()
        );

        return ResponseEntity
                .status(ex.getStatus())
                .body(errorObject);
    }
}

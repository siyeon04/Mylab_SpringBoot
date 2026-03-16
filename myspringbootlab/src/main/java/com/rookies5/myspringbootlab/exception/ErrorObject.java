package com.rookies5.myspringbootlab.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

// 실습2-2 에러 응답 객체
@Getter
@AllArgsConstructor
public class ErrorObject {

    // HTTP 상태 코드 (예: 404, 500)
    private int status;

    // 에러 메시지
    private String message;

    // 에러 발생 시각
    private LocalDateTime timestamp;
}

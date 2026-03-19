package com.rookies5.myspringbootlab.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

// 실습2-3 BookDTO

public class BookDTO {

    // ─ 1. 도서 생성 요청 DTO
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class BookCreateRequest {

        @NotBlank(message = "제목은 필수입니다.")
        private String title;

        @NotBlank(message = "저자는 필수입니다.")
        private String author;

        @NotBlank(message = "ISBN은 필수입니다.")
        @Size(min = 10, max = 13, message = "ISBN은 10~13자리여야 합니다.")
        private String isbn;

        @NotNull(message = "가격은 필수입니다.")
        @Min(value = 0, message = "가격은 0원 이상이어야 합니다.")
        private Integer price;

        private LocalDate publishDate;
    }

    // ─ 2. 도서 수정 요청 DTO
    // null 인 필드는 수정하지 않음 (부분 업데이트)
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class BookUpdateRequest {

        private String title;

        private String author;

        @Min(value = 0, message = "가격은 0원 이상이어야 합니다.")
        private Integer price;

        private LocalDate publishDate;
    }

    // ─ 3. 도서 응답 DTO
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class BookResponse {

        private Long id;
        private String title;
        private String author;
        private String isbn;
        private Integer price;
        private LocalDate publishDate;
    }
}

package com.rookies5.myspringbootlab.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

// 실습2-4 BookDTO - Book + BookDetail 포함

public class BookDTO {

    // ─ 1. 도서 생성 요청 DTO
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Request {

        @NotBlank(message = "제목은 필수입니다.")
        private String title;

        @NotBlank(message = "저자는 필수입니다.")
        private String author;

        @NotBlank(message = "ISBN은 필수입니다.")
        @Pattern(regexp = "\\d{10}|\\d{13}", message = "ISBN은 10자리 또는 13자리 숫자여야 합니다.")
        private String isbn;

        @Min(value = 0, message = "가격은 0 이상이어야 합니다.")
        private Integer price;

        @PastOrPresent(message = "출판일은 현재 또는 과거 날짜여야 합니다.")
        private LocalDate publishDate;

        // 상세 정보 (선택)
        private BookDetailDTO detailRequest;
    }

    // ─ 2. 도서 전체 수정 요청 DTO (PUT)
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class UpdateRequest {

        private String title;
        private String author;
        private String isbn;

        @Min(value = 0, message = "가격은 0 이상이어야 합니다.")
        private Integer price;

        private LocalDate publishDate;

        private BookDetailDTO detailRequest;
    }

    // ─ 3. 도서 부분 수정 요청 DTO (PATCH)
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class PatchRequest {

        private String title;
        private String author;
        private String isbn;
        private Integer price;
        private LocalDate publishDate;

        // BookDetail 부분 수정 포함 가능
        private BookDetailPatchRequest detailRequest;
    }

    // ─ 4. BookDetail 생성/수정 요청 DTO
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class BookDetailDTO {

        private String description;
        private String language;
        private Integer pageCount;
        private String publisher;
        private String coverImageUrl;
        private String edition;
    }

    // ─ 5. BookDetail 부분 수정 요청 DTO (PATCH)
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class BookDetailPatchRequest {

        private String description;
        private String language;
        private Integer pageCount;
        private String publisher;
        private String coverImageUrl;
        private String edition;
    }

    // ─ 6. 도서 응답 DTO
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Response {

        private Long id;
        private String title;
        private String author;
        private String isbn;
        private Integer price;
        private LocalDate publishDate;

        // BookDetail 정보 (없을 수도 있음)
        private BookDetailResponse detail;
    }

    // ─ 7. BookDetail 응답 DTO
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class BookDetailResponse {

        private Long id;
        private String description;
        private String language;
        private Integer pageCount;
        private String publisher;
        private String coverImageUrl;
        private String edition;
    }
}

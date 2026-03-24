package com.rookies5.myspringbootlab.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

// 실습2-4 Book 엔티티 (1:1 관계)

@Entity
@Table(name = "books")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = "bookDetail")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "book_id")
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String author;

    @Column(nullable = false, unique = true)
    private String isbn;

    private Integer price;

    private LocalDate publishDate;

    // 1:1 관계 - Book은 주인이 아님 (mappedBy)
    // CascadeType.ALL : Book 저장/삭제 시 BookDetail도 함께
    @OneToOne(mappedBy = "book",
              cascade = CascadeType.ALL,
              fetch = FetchType.LAZY,
              orphanRemoval = true)
    private BookDetail bookDetail;
}

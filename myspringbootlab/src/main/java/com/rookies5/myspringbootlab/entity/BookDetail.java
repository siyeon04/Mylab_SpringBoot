package com.rookies5.myspringbootlab.entity;

import jakarta.persistence.*;
import lombok.*;

// 실습2-4 BookDetail 엔티티 (1:1 관계의 주인)

@Entity
@Table(name = "book_details")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = "book")
public class BookDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "book_detail_id")
    private Long id;

    private String description;

    private String language;

    private Integer pageCount;

    private String publisher;

    private String coverImageUrl;

    private String edition;

    // 1:1 관계의 주인 - 외래키(book_id)를 직접 관리
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "book_id", unique = true)
    private Book book;
}

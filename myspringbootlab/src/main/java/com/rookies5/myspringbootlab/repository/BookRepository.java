package com.rookies5.myspringbootlab.repository;

import com.rookies5.myspringbootlab.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

// 실습2-1 BookRepository 인터페이스
public interface BookRepository extends JpaRepository<Book, Long> {

    // ISBN으로 도서 단건 조회
    Optional<Book> findByIsbn(String isbn);

    // 저자명으로 도서 목록 조회 (동명이인 가능 → List)
    List<Book> findByAuthor(String author);
}

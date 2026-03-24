package com.rookies5.myspringbootlab.repository;

import com.rookies5.myspringbootlab.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

// 실습2-4 BookRepository
public interface BookRepository extends JpaRepository<Book, Long> {

    // ISBN으로 조회
    Optional<Book> findByIsbn(String isbn);

    // 저자로 조회
    List<Book> findByAuthorContaining(String author);

    // 제목으로 조회
    List<Book> findByTitleContaining(String title);

    // ISBN 중복 체크
    boolean existsByIsbn(String isbn);

    // ID로 조회 + BookDetail Fetch Join (N+1 문제 해결)
    @Query("SELECT s FROM Book s LEFT JOIN FETCH s.bookDetail WHERE s.id = :id")
    Optional<Book> findByIdWithBookDetail(@Param("id") Long id);

    // ISBN으로 조회 + BookDetail Fetch Join
    @Query("SELECT s FROM Book s LEFT JOIN FETCH s.bookDetail WHERE s.isbn = :isbn")
    Optional<Book> findByIsbnWithBookDetail(@Param("isbn") String isbn);
}

package com.rookies5.myspringbootlab.repository;

import com.rookies5.myspringbootlab.entity.BookDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

// 실습2-4 BookDetailRepository

public interface BookDetailRepository extends JpaRepository<BookDetail, Long> {

    // Book ID로 BookDetail 조회
    Optional<BookDetail> findByBookId(Long bookId);

    // 출판사로 BookDetail 조회
    List<BookDetail> findByPublisher(String publisher);

    // BookDetail + Book Fetch Join
    @Query("SELECT sd FROM BookDetail sd JOIN FETCH sd.book WHERE sd.id = :id")
    Optional<BookDetail> findByIdWithBook(@Param("id") Long id);
}

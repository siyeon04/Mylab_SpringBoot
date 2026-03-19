package com.rookies5.myspringbootlab.service;

import com.rookies5.myspringbootlab.dto.BookDTO;
import com.rookies5.myspringbootlab.entity.Book;
import com.rookies5.myspringbootlab.exception.BusinessException;
import com.rookies5.myspringbootlab.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

// 실습2-3 BookService
@Service
@Transactional
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    // ─ 도서 등록
    public BookDTO.BookResponse createBook(BookDTO.BookCreateRequest request) {
        // DTO → Entity 변환
        Book book = Book.builder()
                .title(request.getTitle())
                .author(request.getAuthor())
                .isbn(request.getIsbn())
                .price(request.getPrice())
                .publishDate(request.getPublishDate())
                .build();

        Book saved = bookRepository.save(book);

        // Entity → DTO 변환 후 반환
        return toResponse(saved);
    }

    // ─ 전체 도서 조회
    @Transactional(readOnly = true)
    public List<BookDTO.BookResponse> getAllBooks() {
        return bookRepository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ─ ID로 도서 조회
    @Transactional(readOnly = true)
    public BookDTO.BookResponse getBookById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BusinessException(
                        "ID [" + id + "] 에 해당하는 도서를 찾을 수 없습니다.",
                        HttpStatus.NOT_FOUND
                ));
        return toResponse(book);
    }

    // ─ ISBN으로 도서 조회
    @Transactional(readOnly = true)
    public BookDTO.BookResponse getBookByIsbn(String isbn) {
        Book book = bookRepository.findByIsbn(isbn)
                .orElseThrow(() -> new BusinessException(
                        "ISBN [" + isbn + "] 에 해당하는 도서를 찾을 수 없습니다.",
                        HttpStatus.NOT_FOUND
                ));
        return toResponse(book);
    }

    // ─ 도서 정보 수정
    public BookDTO.BookResponse updateBook(Long id, BookDTO.BookUpdateRequest request) {
        Book existBook = bookRepository.findById(id)
                .orElseThrow(() -> new BusinessException(
                        "ID [" + id + "] 에 해당하는 도서를 찾을 수 없습니다.",
                        HttpStatus.NOT_FOUND
                ));

        // 변경이 필요한 필드만 업데이트
        if (request.getTitle() != null) {
            existBook.setTitle(request.getTitle());
        }
        if (request.getAuthor() != null) {
            existBook.setAuthor(request.getAuthor());
        }
        if (request.getPrice() != null) {
            existBook.setPrice(request.getPrice());
        }
        if (request.getPublishDate() != null) {
            existBook.setPublishDate(request.getPublishDate());
        }

        Book updated = bookRepository.save(existBook);
        return toResponse(updated);
    }

    // ─ 도서 삭제
    public void deleteBook(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BusinessException(
                        "ID [" + id + "] 에 해당하는 도서를 찾을 수 없습니다.",
                        HttpStatus.NOT_FOUND
                ));
        bookRepository.delete(book);
    }

    // ─ Entity → BookResponse DTO 변환 헬퍼 메서드
    private BookDTO.BookResponse toResponse(Book book) {
        return BookDTO.BookResponse.builder()
                .id(book.getId())
                .title(book.getTitle())
                .author(book.getAuthor())
                .isbn(book.getIsbn())
                .price(book.getPrice())
                .publishDate(book.getPublishDate())
                .build();
    }
}

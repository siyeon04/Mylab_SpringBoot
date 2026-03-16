package com.rookies5.myspringbootlab.controller;

import com.rookies5.myspringbootlab.entity.Book;
import com.rookies5.myspringbootlab.exception.BusinessException;
import com.rookies5.myspringbootlab.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// 실습2-2 BookRestController

@RestController
@RequestMapping("/api/books")
public class BookRestController {

    @Autowired
    private BookRepository bookRepository;

    // ─ POST /api/books : 새 도서 등록
    @PostMapping
    public ResponseEntity<Book> createBook(@RequestBody Book book) {
        Book saved = bookRepository.save(book);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // ─ GET /api/books : 모든 도서 조회
    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {
        List<Book> books = bookRepository.findAll();
        return ResponseEntity.ok(books);
    }

    // ─ GET /api/books/{id} : ID로 특정 도서 조회
    // Optional의 map() / orElse() 사용
    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
        return bookRepository.findById(id)
                .map(book -> ResponseEntity.ok(book))
                .orElse(ResponseEntity.notFound().build());
    }

    // ─ GET /api/books/isbn/{isbn} : ISBN으로 도서 조회
    // BusinessException + DefaultExceptionAdvice 사용
    @GetMapping("/isbn/{isbn}")
    public Book getBookByIsbn(@PathVariable String isbn) {
        return bookRepository.findByIsbn(isbn)
                .orElseThrow(() -> new BusinessException(
                        "ISBN [" + isbn + "] 에 해당하는 도서를 찾을 수 없습니다.",
                        HttpStatus.NOT_FOUND
                ));
    }

    // ─ PUT /api/books/{id} : 도서 정보 수정
    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable Long id,
                                           @RequestBody Book bookRequest) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BusinessException(
                        "ID [" + id + "] 에 해당하는 도서를 찾을 수 없습니다.",
                        HttpStatus.NOT_FOUND
                ));

        book.setTitle(bookRequest.getTitle());
        book.setAuthor(bookRequest.getAuthor());
        book.setIsbn(bookRequest.getIsbn());
        book.setPrice(bookRequest.getPrice());
        book.setPublishDate(bookRequest.getPublishDate());

        Book updated = bookRepository.save(book);
        return ResponseEntity.ok(updated);
    }

    // ─ DELETE /api/books/{id} : 도서 삭제
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BusinessException(
                        "ID [" + id + "] 에 해당하는 도서를 찾을 수 없습니다.",
                        HttpStatus.NOT_FOUND
                ));

        bookRepository.delete(book);
        return ResponseEntity.noContent().build(); // 204 No Content
    }
}

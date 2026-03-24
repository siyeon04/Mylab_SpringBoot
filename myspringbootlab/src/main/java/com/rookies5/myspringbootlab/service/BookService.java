package com.rookies5.myspringbootlab.service;

import com.rookies5.myspringbootlab.dto.BookDTO;
import com.rookies5.myspringbootlab.entity.Book;
import com.rookies5.myspringbootlab.entity.BookDetail;
import com.rookies5.myspringbootlab.exception.BusinessException;
import com.rookies5.myspringbootlab.exception.ErrorCode;
import com.rookies5.myspringbootlab.repository.BookDetailRepository;
import com.rookies5.myspringbootlab.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

// 실습2-4 BookService

@Service
@Transactional
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private BookDetailRepository bookDetailRepository;

    // ─ 도서 등록
    public BookDTO.Response createBook(BookDTO.Request request) {
        // ISBN 중복 체크
        if (bookRepository.existsByIsbn(request.getIsbn())) {
            throw new BusinessException(ErrorCode.ISBN_DUPLICATE, request.getIsbn());
        }

        // Book 엔티티 생성
        Book book = Book.builder()
                .title(request.getTitle())
                .author(request.getAuthor())
                .isbn(request.getIsbn())
                .price(request.getPrice())
                .publishDate(request.getPublishDate())
                .build();

        // BookDetail 있으면 함께 생성
        if (request.getDetailRequest() != null) {
            BookDetail bookDetail = BookDetail.builder()
                    .description(request.getDetailRequest().getDescription())
                    .language(request.getDetailRequest().getLanguage())
                    .pageCount(request.getDetailRequest().getPageCount())
                    .publisher(request.getDetailRequest().getPublisher())
                    .coverImageUrl(request.getDetailRequest().getCoverImageUrl())
                    .edition(request.getDetailRequest().getEdition())
                    .book(book)
                    .build();
            book.setBookDetail(bookDetail);
        }

        return toResponse(bookRepository.save(book));
    }

    // ─ 전체 도서 조회
    @Transactional(readOnly = true)
    public List<BookDTO.Response> getAllBooks() {
        return bookRepository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ─ ID로 도서 조회 (Fetch Join)
    @Transactional(readOnly = true)
    public BookDTO.Response getBookById(Long id) {
        Book book = bookRepository.findByIdWithBookDetail(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.BOOK_NOT_FOUND));
        return toResponse(book);
    }

    // ─ ISBN으로 도서 조회 (Fetch Join)
    @Transactional(readOnly = true)
    public BookDTO.Response getBookByIsbn(String isbn) {
        Book book = bookRepository.findByIsbnWithBookDetail(isbn)
                .orElseThrow(() -> new BusinessException(ErrorCode.BOOK_NOT_FOUND));
        return toResponse(book);
    }

    // ─ 저자로 도서 검색
    @Transactional(readOnly = true)
    public List<BookDTO.Response> getBooksByAuthor(String author) {
        return bookRepository.findByAuthorContaining(author)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ─ 제목으로 도서 검색
    @Transactional(readOnly = true)
    public List<BookDTO.Response> getBooksByTitle(String title) {
        return bookRepository.findByTitleContaining(title)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ─ 도서 전체 수정 (PUT)
    public BookDTO.Response updateBook(Long id, BookDTO.UpdateRequest request) {
        Book book = bookRepository.findByIdWithBookDetail(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.BOOK_NOT_FOUND));

        // ISBN 변경 시 중복 체크
        if (!book.getIsbn().equals(request.getIsbn()) &&
                bookRepository.existsByIsbn(request.getIsbn())) {
            throw new BusinessException(ErrorCode.ISBN_DUPLICATE, request.getIsbn());
        }

        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setIsbn(request.getIsbn());
        book.setPrice(request.getPrice());
        book.setPublishDate(request.getPublishDate());

        // BookDetail 처리
        if (request.getDetailRequest() != null) {
            if (book.getBookDetail() == null) {
                // 기존에 없으면 새로 생성
                BookDetail detail = BookDetail.builder()
                        .book(book)
                        .build();
                book.setBookDetail(detail);
            }
            updateBookDetail(book.getBookDetail(), request.getDetailRequest());
        }

        return toResponse(bookRepository.save(book));
    }

    // ─ 도서 부분 수정 (PATCH)
    public BookDTO.Response patchBook(Long id, BookDTO.PatchRequest request) {
        Book book = bookRepository.findByIdWithBookDetail(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.BOOK_NOT_FOUND));

        // null 체크 후 변경된 필드만 업데이트
        if (request.getTitle() != null)       book.setTitle(request.getTitle());
        if (request.getAuthor() != null)      book.setAuthor(request.getAuthor());
        if (request.getPrice() != null)       book.setPrice(request.getPrice());
        if (request.getPublishDate() != null) book.setPublishDate(request.getPublishDate());

        // ISBN 변경 시 중복 체크
        if (request.getIsbn() != null) {
            if (!book.getIsbn().equals(request.getIsbn()) &&
                    bookRepository.existsByIsbn(request.getIsbn())) {
                throw new BusinessException(ErrorCode.ISBN_DUPLICATE, request.getIsbn());
            }
            book.setIsbn(request.getIsbn());
        }

        // BookDetail 부분 수정
        if (request.getDetailRequest() != null) {
            if (book.getBookDetail() == null) {
                BookDetail detail = BookDetail.builder().book(book).build();
                book.setBookDetail(detail);
            }
            patchBookDetail(book.getBookDetail(), request.getDetailRequest());
        }

        return toResponse(bookRepository.save(book));
    }

    // ─ BookDetail만 부분 수정 (PATCH /api/books/{id}/detail)
    public BookDTO.Response patchBookDetail(Long bookId,
                                            BookDTO.BookDetailPatchRequest request) {
        Book book = bookRepository.findByIdWithBookDetail(bookId)
                .orElseThrow(() -> new BusinessException(ErrorCode.BOOK_NOT_FOUND));

        if (book.getBookDetail() == null) {
            BookDetail detail = BookDetail.builder().book(book).build();
            book.setBookDetail(detail);
        }

        patchBookDetail(book.getBookDetail(), request);
        return toResponse(bookRepository.save(book));
    }

    // ─ 도서 삭제
    public void deleteBook(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.BOOK_NOT_FOUND));
        bookRepository.delete(book); // CascadeType.ALL → BookDetail도 함께 삭제
    }

    // ─ 헬퍼: BookDetail 전체 수정
    private void updateBookDetail(BookDetail detail, BookDTO.BookDetailDTO req) {
        detail.setDescription(req.getDescription());
        detail.setLanguage(req.getLanguage());
        detail.setPageCount(req.getPageCount());
        detail.setPublisher(req.getPublisher());
        detail.setCoverImageUrl(req.getCoverImageUrl());
        detail.setEdition(req.getEdition());
    }

    // ─ 헬퍼: BookDetail 부분 수정
    private void patchBookDetail(BookDetail detail, BookDTO.BookDetailPatchRequest req) {
        if (req.getDescription() != null)  detail.setDescription(req.getDescription());
        if (req.getLanguage() != null)     detail.setLanguage(req.getLanguage());
        if (req.getPageCount() != null)    detail.setPageCount(req.getPageCount());
        if (req.getPublisher() != null)    detail.setPublisher(req.getPublisher());
        if (req.getCoverImageUrl() != null) detail.setCoverImageUrl(req.getCoverImageUrl());
        if (req.getEdition() != null)      detail.setEdition(req.getEdition());
    }

    // ─ 헬퍼: Entity → Response DTO 변환
    public BookDTO.Response toResponse(Book book) {
        BookDTO.BookDetailResponse detailResponse = null;

        if (book.getBookDetail() != null) {
            BookDetail d = book.getBookDetail();
            detailResponse = BookDTO.BookDetailResponse.builder()
                    .id(d.getId())
                    .description(d.getDescription())
                    .language(d.getLanguage())
                    .pageCount(d.getPageCount())
                    .publisher(d.getPublisher())
                    .coverImageUrl(d.getCoverImageUrl())
                    .edition(d.getEdition())
                    .build();
        }

        return BookDTO.Response.builder()
                .id(book.getId())
                .title(book.getTitle())
                .author(book.getAuthor())
                .isbn(book.getIsbn())
                .price(book.getPrice())
                .publishDate(book.getPublishDate())
                .detail(detailResponse)
                .build();
    }
}

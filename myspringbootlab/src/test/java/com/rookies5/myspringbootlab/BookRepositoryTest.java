package com.rookies5.myspringbootlab;

import com.rookies5.myspringbootlab.entity.Book;
import com.rookies5.myspringbootlab.repository.BookRepository;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

// 실습2-1 BookRepository 테스트 케이스

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    // 테스트용 도서 데이터
    private static final String ISBN_1 = "9788956746425";
    private static final String ISBN_2 = "9788956746432";

    // 테스트 시작 전 데이터 초기화
    @BeforeEach
    void setUp() {
        bookRepository.deleteAll();

        bookRepository.save(Book.builder()
                .title("스프링 부트 입문")
                .author("홍길동")
                .isbn(ISBN_1)
                .price(30000)
                .publishDate(LocalDate.of(2025, 5, 7))
                .build());

        bookRepository.save(Book.builder()
                .title("JPA 프로그래밍")
                .author("박둘리")
                .isbn(ISBN_2)
                .price(35000)
                .publishDate(LocalDate.of(2025, 4, 30))
                .build());
    }

    // 도서 등록 테스트
    @Test
    @Order(1)
    @DisplayName("도서 등록 테스트")
    void testCreateBook() {
        Book newBook = Book.builder()
                .title("테스트 책")
                .author("테스트 저자")
                .isbn("9999999999999")
                .price(20000)
                .publishDate(LocalDate.now())
                .build();

        Book saved = bookRepository.save(newBook);

        System.out.println("저장된 도서: " + saved);

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getTitle()).isEqualTo("테스트 책");
        assertThat(saved.getAuthor()).isEqualTo("테스트 저자");
    }

    // ISBN으로 도서 조회 테스트
    @Test
    @Order(2)
    @DisplayName("ISBN으로 도서 조회 테스트")
    void testFindByIsbn() {
        Optional<Book> result = bookRepository.findByIsbn(ISBN_1);

        System.out.println("ISBN 조회 결과: " + result);

        assertThat(result).isPresent();
        assertThat(result.get().getTitle()).isEqualTo("스프링 부트 입문");
        assertThat(result.get().getAuthor()).isEqualTo("홍길동");
    }

    // 저자명으로 도서 목록 조회 테스트
    @Test
    @Order(3)
    @DisplayName("저자명으로 도서 목록 조회 테스트")
    void testFindByAuthor() {
        List<Book> result = bookRepository.findByAuthorContaining("박둘리");

        System.out.println("저자 조회 결과: " + result);

        assertThat(result).isNotEmpty();
        assertThat(result.get(0).getTitle()).isEqualTo("JPA 프로그래밍");
        assertThat(result.get(0).getIsbn()).isEqualTo(ISBN_2);
    }

    // 도서 정보 수정 테스트
    @Test
    @Order(4)
    @DisplayName("도서 정보 수정 테스트")
    void testUpdateBook() {
        // ISBN으로 조회 후 수정
        Book book = bookRepository.findByIsbn(ISBN_1).get();
        book.setTitle("스프링 부트 완전 정복");
        book.setPrice(40000);

        Book updated = bookRepository.save(book);

        System.out.println("수정된 도서: " + updated);

        assertThat(updated.getTitle()).isEqualTo("스프링 부트 완전 정복");
        assertThat(updated.getPrice()).isEqualTo(40000);
        // ISBN과 ID는 변경되지 않음
        assertThat(updated.getIsbn()).isEqualTo(ISBN_1);
    }

    // 도서 삭제 테스트
    @Test
    @Order(5)
    @DisplayName("도서 삭제 테스트")
    void testDeleteBook() {
        Book book = bookRepository.findByIsbn(ISBN_2).get();
        Long deletedId = book.getId();

        bookRepository.delete(book);

        Optional<Book> result = bookRepository.findById(deletedId);

        System.out.println("삭제 후 조회 결과: " + result);

        assertThat(result).isEmpty(); // 삭제됐으므로 비어있어야 함
    }
}

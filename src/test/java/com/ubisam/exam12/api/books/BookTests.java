package com.ubisam.exam12.api.books;

import static io.u2ware.common.docs.MockMvcRestDocs.is2xx;
import static io.u2ware.common.docs.MockMvcRestDocs.post;
import static io.u2ware.common.docs.MockMvcRestDocs.get;
import static io.u2ware.common.docs.MockMvcRestDocs.print;
import static io.u2ware.common.docs.MockMvcRestDocs.put;
import static io.u2ware.common.docs.MockMvcRestDocs.delete;
import static io.u2ware.common.docs.MockMvcRestDocs.result;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.test.web.servlet.MockMvc;

import com.ubisam.exam12.domain.Book;

import io.u2ware.common.data.jpa.repository.query.JpaSpecificationBuilder;

@SpringBootTest
@AutoConfigureMockMvc
public class BookTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private BookDocs docs;

    @Autowired
    private BookRepository bookRepository;

    // CRUD
    @Test
    public void contextLoads() throws Exception {

        // Create - C
        mockMvc.perform(post("/api/books").content(docs::newEntity, "책1")).andDo(print()).andExpect(is2xx())
                .andDo(result(docs::context, "entity1"));

        // Read - R
        String url = docs.context("entity1", "$._links.self.href");
        mockMvc.perform(get(url)).andExpect(is2xx());

        // Update - U
        Map<String, Object> entity = docs.context("entity1", "$");
        mockMvc.perform(put(url).content(docs::updateEntity, entity, "책1234")).andExpect(is2xx());

        // Delete - D
        mockMvc.perform(delete(url)).andExpect(is2xx());

    }

    // Handler
    @Test
    public void contextLoads2() throws Exception {

        // Specification : 동적 쿼리를 만들기 위한 인터페이스
        Specification<Book> spec;
        List<Book> result;
        boolean hasResult;

        List<Book> bookList = new ArrayList<>();
        for (int i = 1; i <= 40; i++) {
            bookList.add(docs.newEntity("책이름" + i, "내용" + i, "작가" + i, "유형" + i));
        }
        bookRepository.saveAll(bookList);

        // 1. 이름으로 검색
        JpaSpecificationBuilder<Book> query = JpaSpecificationBuilder.of(Book.class);
        spec = query.where().and().eq("bookName", "책이름5").build();
        result = bookRepository.findAll(spec);
        hasResult = result.stream().anyMatch(u -> "책이름5".equals(u.getBookName()));

        // assertEquals(expected, actual) : 기댓값과 실제값이 같은지 확인한다.
        // expected : 내가 기대하는 값
        // actual : 실제 코드 실행 결과
        assertEquals(true, hasResult);

        // 2. 내용으로 검색
        JpaSpecificationBuilder<Book> query1 = JpaSpecificationBuilder.of(Book.class);
        spec = query1.where().and().eq("bookContent", "내용11").build();
        result = bookRepository.findAll(spec);
        hasResult = result.stream().anyMatch(u -> "내용11".equals(u.getBookContent()));
        assertEquals(true, hasResult);

        // 3. 작가로 검색
        JpaSpecificationBuilder<Book> query2 = JpaSpecificationBuilder.of(Book.class);
        spec = query2.where().and().eq("bookAuthor", "작가22").build();
        result = bookRepository.findAll(spec);
        hasResult = result.stream().anyMatch(u -> "작가22".equals(u.getBookAuthor()));
        assertEquals(true, hasResult);

        // 4. 유형으로 검색
        JpaSpecificationBuilder<Book> query3 = JpaSpecificationBuilder.of(Book.class);
        spec = query3.where().and().eq("bookType", "유형33").build();
        result = bookRepository.findAll(spec);
        hasResult = result.stream().anyMatch(u -> "유형33".equals(u.getBookType()));
        assertEquals(true, hasResult);

    }

    // Search
    @Test
    public void contextLoads3() throws Exception {

        List<Book> bookList = new ArrayList<>();
        for (int i = 1; i <= 40; i++) {
            bookList.add(docs.newEntity("책이름" + i, "내용" + i, "작가" + i, "유형" + i));
        }
        bookRepository.saveAll(bookList);

        String url = "/api/books/search/";

        // 1. 이름으로 Search
        mockMvc.perform(get("/api/books/search/findByBookName").param("bookName", "책이름2")).andExpect(is2xx());

        // 2. 내용으로 Search
        mockMvc.perform(get("/api/books/search/findByBookContent").param("bookContent", "내용11")).andExpect(is2xx());

        // 3. 작가로 Search
        mockMvc.perform(get("/api/books/search/findByBookAuthor").param("bookAuthor", "작가23")).andExpect(is2xx());

        // 4. 유형으로 Search
        mockMvc.perform(get("/api/books/search/findByBookType").param("bookType", "유형35")).andExpect(is2xx());

        // 5. 페이지네이션 - 10개씩 4페이지
        mockMvc.perform(get("/api/books").param("size", "10")).andExpect(is2xx()).andDo(print());

        // 6. 정렬
        mockMvc.perform(get("/api/books").param("sort", "bookAuthor,desc")).andExpect(is2xx()).andDo(print());

    }

}

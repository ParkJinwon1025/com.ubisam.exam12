package com.ubisam.exam12.api.bookShelves;

import static io.u2ware.common.docs.MockMvcRestDocs.is2xx;
import static io.u2ware.common.docs.MockMvcRestDocs.post;
import static io.u2ware.common.docs.MockMvcRestDocs.put;
import static io.u2ware.common.docs.MockMvcRestDocs.delete;
import static io.u2ware.common.docs.MockMvcRestDocs.print;
import static io.u2ware.common.docs.MockMvcRestDocs.result;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import com.ubisam.exam12.domain.BookShelf;

import io.u2ware.common.data.jpa.repository.query.JpaSpecificationBuilder;

@SpringBootTest
@AutoConfigureMockMvc
public class BookShelfTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private BookShelfDocs docs;

    @Autowired
    private BookShelfRepository bookShelfRepository;

    // CRUD
    @Test
    public void contextLoads() throws Exception {

        // CRUD - Create
        mockMvc.perform(post("/api/bookShelves").content(docs::newEntity, "bookShelf1")).andDo(print())
                .andExpect(is2xx()).andDo(result(docs::context, "entity1"));

        // CRUD - Read
        String url = docs.context("entity1", "$._links.self.href");
        mockMvc.perform(post(url)).andExpect(is2xx());

        // CRUD - Update
        Map<String, Object> entity = docs.context("entity1", "$");
        mockMvc.perform(put(url).content(docs::updateEntity, entity, "bookShelf4321")).andExpect(is2xx());

        // CRUD - Delete
        mockMvc.perform(delete(url)).andExpect(is2xx());

    }

    // Handler
    @Test
    public void contextLoads2() throws Exception {

        List<BookShelf> result;
        boolean hasResult;

        List<BookShelf> bookShelfList = new ArrayList<>();
        for (int i = 1; i <= 40; i++) {
            bookShelfList.add(docs.newEntity("선반이름" + i, "선반설명" + i));
        }

        bookShelfRepository.saveAll(bookShelfList);

        // 1. 선반이름으로 검색
        // stream : 리스트를 반복문으로 처리
        // anyMatch : 조건을 만족하는 요소가 하나라도 있으면 true 반환
        JpaSpecificationBuilder<BookShelf> query = JpaSpecificationBuilder.of(BookShelf.class);
        query.where().and().eq("bookShelfName", "선반이름31");
        result = bookShelfRepository.findAll(query.build());
        hasResult = result.stream().anyMatch(u -> "선반이름31".equals(u.getBookShelfName()));
        assertEquals(true, hasResult);

        // 2. 선반설명으로 검색
        JpaSpecificationBuilder<BookShelf> query1 = JpaSpecificationBuilder.of(BookShelf.class);
        query1.where().and().eq("bookShelfDescription", "선반설명29");
        result = bookShelfRepository.findAll(query1.build());
        hasResult = result.stream().anyMatch(u -> "선반설명29".equals(u.getBookShelfDescription()));
        assertEquals(true, hasResult);

    }

    // Search
    @Test
    public void contextLoads3() throws Exception {

        List<BookShelf> bookShelfList = new ArrayList<>();
        for (int i = 1; i <= 40; i++) {
            bookShelfList.add(docs.newEntity("선반이름" + i, "선반설명" + i));
        }

        bookShelfRepository.saveAll(bookShelfList);

        String url = "/api/bookShelves/search";

        // 1. 선반이름으로 검색
        mockMvc.perform(post(url).content(docs::setSearchName, "선반이름33")).andExpect(is2xx());

        // 2. 선반설명으로 검색
        mockMvc.perform(post(url).content(docs::setSearchDescription, "선반설명5")).andExpect(is2xx());

        // 3. 페이지네이션 : 5개씩 8페이지
        mockMvc.perform(post(url).content(docs::setSearchName, "").param("size", "5")).andDo(print())
                .andExpect(is2xx());

        // 4. 정렬 (이름을 내림차순으로)
        mockMvc.perform(post(url).param("sort", "bookShelfName,desc")).andDo(print())
                .andExpect(is2xx());
    }
}

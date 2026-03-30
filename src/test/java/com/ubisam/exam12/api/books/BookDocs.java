package com.ubisam.exam12.api.books;

import java.util.Map;

import org.springframework.stereotype.Component;

import com.ubisam.exam12.domain.Book;

import io.u2ware.common.docs.MockMvcRestDocs;

@Component
public class BookDocs extends MockMvcRestDocs {

    public Book newEntity(String... entity) {
        Book book = new Book();
        book.setBookName(entity.length > 0 ? entity[0] : super.randomText("bookName"));
        book.setBookContent(entity.length > 1 ? entity[1] : super.randomText("bookContent"));
        book.setBookAuthor(entity.length > 2 ? entity[2] : super.randomText("bookAuthor"));
        book.setBookType(entity.length > 3 ? entity[3] : super.randomText("bookType"));
        return book;
    }

    public Map<String, Object> updateEntity(Map<String, Object> entity, String name) {
        entity.put("bookName", name);
        return entity;
    }

}

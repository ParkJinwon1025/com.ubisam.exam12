package com.ubisam.exam12.api.bookShelves;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Component;

import com.ubisam.exam12.domain.BookShelf;

import io.u2ware.common.docs.MockMvcRestDocs;

@Component
public class BookShelfDocs extends MockMvcRestDocs {

    public BookShelf newEntity(String... entity) {
        BookShelf bookShelf = new BookShelf();
        bookShelf.setBookShelfName(entity.length > 0 ? entity[0] : super.randomText("bookShelfName"));
        bookShelf.setBookShelfDescription(entity.length > 1 ? entity[1] : super.randomText("bookShelfDescription"));
        return bookShelf;
    }

    public Map<String, Object> updateEntity(Map<String, Object> entity, String name) {
        entity.put("bookShelfName", name);
        return entity;
    }

    public Map<String, Object> setSearchName(String name) {
        Map<String, Object> entity = new HashMap<>();
        entity.put("searchName", name);
        return entity;
    }

    public Map<String, Object> setSearchDescription(String description) {
        Map<String, Object> entity = new HashMap<>();
        entity.put("searchDescription", description);
        return entity;
    }

}

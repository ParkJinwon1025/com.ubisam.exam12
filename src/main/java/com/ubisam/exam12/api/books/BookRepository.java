package com.ubisam.exam12.api.books;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.ubisam.exam12.domain.Book;
import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long>, JpaSpecificationExecutor<Book> {

    List<Book> findByBookName(String bookName);

    List<Book> findByBookContent(String bookContent);

    List<Book> findByBookAuthor(String bookAuthor);

    List<Book> findByBookType(String bookType);

}

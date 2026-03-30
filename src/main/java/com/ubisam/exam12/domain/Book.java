package com.ubisam.exam12.domain;

// import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
// import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "example_book")
public class Book {

    @Id
    @GeneratedValue
    private Long id;

    private String bookName;
    private String bookContent;
    private String bookAuthor;
    private String bookType;

    // 한 개의 책은 여러 개의 선반에 들어가 있을 수 있음.
    // 여러 개의 선반에 같은 책이 각각 들어가 있을 수도 있음.
    // @ManyToMany
    // private List<BookShelf> bookShelf;

}

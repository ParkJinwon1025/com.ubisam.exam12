package com.ubisam.exam12.domain;

// import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
// import jakarta.persistence.ManyToMany;
// import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.Data;

@Data
@Entity
@Table(name = "example_bookShelf")
public class BookShelf {

    @Id
    @GeneratedValue
    private Long id;

    private String bookShelfName;
    private String bookShelfDescription;

    // 하나의 선반에 여러 개의 책이 들어감.
    // 여러 개의 선반이 같은 책을 가지고 있을 수 있음.
    // @ManyToMany
    // private List<Book> bookLists;

    @Transient
    private String searchName;

    @Transient
    private String searchDescription;

}

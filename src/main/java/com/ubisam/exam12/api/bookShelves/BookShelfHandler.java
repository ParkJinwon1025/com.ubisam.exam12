package com.ubisam.exam12.api.bookShelves;

import java.io.Serializable;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.rest.core.annotation.HandleAfterCreate;
import org.springframework.data.rest.core.annotation.HandleAfterDelete;
import org.springframework.data.rest.core.annotation.HandleAfterSave;
import org.springframework.data.rest.core.annotation.HandleBeforeCreate;
import org.springframework.data.rest.core.annotation.HandleBeforeDelete;
import org.springframework.data.rest.core.annotation.HandleBeforeSave;
import org.springframework.data.rest.core.annotation.RepositoryEventHandler;
import org.springframework.stereotype.Component;

import com.ubisam.exam12.domain.BookShelf;

import io.u2ware.common.data.jpa.repository.query.JpaSpecificationBuilder;
import io.u2ware.common.data.rest.core.annotation.HandleAfterRead;
import io.u2ware.common.data.rest.core.annotation.HandleBeforeRead;

@Component
@RepositoryEventHandler
public class BookShelfHandler {

    @HandleBeforeRead
    public void handleBeforeRead(BookShelf e, Specification<BookShelf> spec) {

        System.out.println("[HandleBeforeRead] :" + e);
        JpaSpecificationBuilder<BookShelf> query = JpaSpecificationBuilder.of(BookShelf.class);
        query.where().and().eq("bookShelfName", e.getBookShelfName())
                .and().eq("bookShelfDescription", e.getBookShelfDescription()).build(spec);

    }

    @HandleAfterRead
    public void afterRead(BookShelf e, Serializable r) throws Exception {

        System.out.println("[HandleAfterRead]" + e);
        System.out.println("[HandleAfterRead]" + r);

    }

    // Create, Delete, Save만 JPA가 지원해줌.
    @HandleBeforeCreate
    public void beforeCreate(BookShelf e) throws Exception {

        System.out.println("[HandleBeforeCreate]" + e);

    }

    @HandleAfterCreate
    public void afterCreate(BookShelf e) throws Exception {

        System.out.println("[HandleAfterCreate]" + e);

    }

    @HandleBeforeSave
    public void beforeSave(BookShelf e) throws Exception {

        System.out.println("[HandlebeforeSave]" + e);

    }

    @HandleAfterSave
    public void afterSave(BookShelf e) throws Exception {

        System.out.println("[HandleAfterSave]" + e);

    }

    @HandleBeforeDelete
    public void beforeDelete(BookShelf e) throws Exception {

        System.out.println("[HandlebeforeDelete]" + e);

    }

    @HandleAfterDelete
    public void afterDelete(BookShelf e) throws Exception {

        System.out.println("[HandleAfterDelete]" + e);

    }

}

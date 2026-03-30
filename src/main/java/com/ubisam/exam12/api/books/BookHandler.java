package com.ubisam.exam12.api.books;

import org.springframework.data.rest.core.annotation.HandleAfterCreate;
import org.springframework.data.rest.core.annotation.HandleAfterDelete;
import org.springframework.data.rest.core.annotation.HandleAfterSave;
import org.springframework.data.rest.core.annotation.HandleBeforeCreate;
import org.springframework.data.rest.core.annotation.HandleBeforeDelete;
import org.springframework.data.rest.core.annotation.HandleBeforeSave;
import org.springframework.data.rest.core.annotation.RepositoryEventHandler;
import org.springframework.stereotype.Component;

import com.ubisam.exam12.domain.Book;

@Component
@RepositoryEventHandler
public class BookHandler {

    @HandleBeforeCreate
    public void handleBeforeCreate(Book e) throws Exception {
        // 로그 찍기
        // 테스트에서는 System.out.println을 사용하지만 실제 현장에서는 LOG 사용
        System.out.println("[HandleBeforeCreate] : " + e);
    }

    @HandleAfterCreate
    public void afterCreate(Book p) throws Exception {
        // 로그 코드 작성 (Auditing)
        // 테스트에는 sysout으로 작성하나 실제는 log 사용
        System.out.println("[HandleAfterCreate]" + p);

    }

    @HandleBeforeSave
    public void beforeSave(Book p) throws Exception {
        // 로그 코드 작성 (Auditing)
        // 테스트에는 sysout으로 작성하나 실제는 log 사용
        System.out.println("[HandlebeforeSave]" + p);

    }

    @HandleAfterSave
    public void afterSave(Book p) throws Exception {
        // 로그 코드 작성 (Auditing)
        // 테스트에는 sysout으로 작성하나 실제는 log 사용
        System.out.println("[HandleAfterSave]" + p);

    }

    @HandleBeforeDelete
    public void beforeDelete(Book p) throws Exception {
        // 로그 코드 작성 (Auditing)
        // 테스트에는 sysout으로 작성하나 실제는 log 사용
        System.out.println("[HandlebeforeDelete]" + p);

    }

    @HandleAfterDelete
    public void afterDelete(Book p) throws Exception {
        // 로그 코드 작성 (Auditing)
        // 테스트에는 sysout으로 작성하나 실제는 log 사용
        System.out.println("[HandleAfterSave]" + p);

    }

}

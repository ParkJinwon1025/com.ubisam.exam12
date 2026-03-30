package com.ubisam.exam12.api.bookShelves;

import com.ubisam.exam12.domain.BookShelf;

import io.u2ware.common.data.jpa.repository.RestfulJpaRepository;

public interface BookShelfRepository extends RestfulJpaRepository<BookShelf, Long> {

}

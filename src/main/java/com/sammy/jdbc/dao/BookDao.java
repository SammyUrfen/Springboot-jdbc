package com.sammy.jdbc.dao;

import com.sammy.jdbc.domain.Book;

import java.util.List;
import java.util.Optional;

public interface BookDao {
    void create(Book book);

    Optional<Book> findOne(String s);

    List<Book> find();

    void update(String isbn, Book book);

    void delete(String s);
}

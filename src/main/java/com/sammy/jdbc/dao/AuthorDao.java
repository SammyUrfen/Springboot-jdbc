package com.sammy.jdbc.dao;

import com.sammy.jdbc.domain.Author;

import java.util.List;
import java.util.Optional;

public interface AuthorDao {
    void create(Author author);

    Optional<Author> findOne(long l);

    List<Author> find();

    void update(Author author);

    void delete(long l);
}

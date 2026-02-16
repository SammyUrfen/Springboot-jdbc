package com.sammy.jdbc.dao;

import com.sammy.jdbc.dao.impl.AuthorDaoImpl;
import com.sammy.jdbc.domain.Author;
import com.sammy.jdbc.util.TestDataUtil;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.jdbc.core.JdbcTemplate;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class AuthorDaoImplTests {
    @Mock
    private JdbcTemplate jdbcTemplate;

    @InjectMocks
    private  AuthorDaoImpl underTest;

    @Test
    public void testThatCreateAuthorGeneratesCorrectSQL() {
        Author author = TestDataUtil.createTestAuthorA();

        underTest.create(author);

        verify(jdbcTemplate).update(
                eq("INSERT INTO authors (name, age) VALUES (?, ?)"),
                eq("Abigail Rose"), eq(80)
        );
    }

    @Test
    public void testThatFindOneGeneratesTheCorrectSQL() {
        underTest.findOne(1L);
        verify(jdbcTemplate).query(
                eq("SELECT id, name, age FROM authors WHERE id = ? LIMIT 1"),
                ArgumentMatchers.<AuthorDaoImpl.AuthorRowMapper>any(), eq(1L)
        );
    }

    @Test
    public void testThatFindManyGeneratesCorrectSQL() {
        underTest.find();
        verify(jdbcTemplate).query(
                eq("SELECT id, name, age FROM authors"),
                ArgumentMatchers.<AuthorDaoImpl.AuthorRowMapper>any()
        );
    }

    @Test
    public void testThatUpdateGeneratesCorrectSQL() {
        Author author = TestDataUtil.createTestAuthorA();
        author.setId(1L);
        underTest.update(author);
        verify(jdbcTemplate).update(
                eq("UPDATE authors SET name = ?, age = ? WHERE id = ?"),
                eq("Abigail Rose"), eq(80), eq(1L)
        );
    }


    @Test
    public void testThatDeleteGeneratesTheCorrectSQL() {
        underTest.delete(1l);
        verify(jdbcTemplate).update(
            "DELETE FROM authors WHERE id = ?",
                1L
        );
    }
}

package com.sammy.jdbc.dao;

import com.sammy.jdbc.dao.impl.AuthorDaoImpl;
import com.sammy.jdbc.domain.Author;
import com.sammy.jdbc.util.TestDataUtil;
import org.checkerframework.checker.units.qual.A;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ExtendWith(SpringExtension.class)
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class AuthorDaoImplIntegrationTests {
    private AuthorDaoImpl underTest;
    private JdbcTemplate jdbcTemplate;

    @Autowired
    public AuthorDaoImplIntegrationTests(AuthorDaoImpl underTest, JdbcTemplate jdbcTemplate) {
        this.underTest = underTest;
        this.jdbcTemplate = jdbcTemplate;
    }


    @Test
    public void testThatAuthorCanBeCreatedAndRecalled() {
        Author author = TestDataUtil.createTestAuthorA();
        underTest.create(author);
        Optional<Author> result = underTest.findOne(1L);
        assertThat(result).isPresent();
        assertThat(result.get().getName()).isEqualTo(author.getName());
        assertThat(result.get().getAge()).isEqualTo(author.getAge());
    }

    @Test
    public void testThatMultipleAuthorsCanBeCreatedAndRecalled() {
        Author authorA = TestDataUtil.createTestAuthorA();
        Author authorB = TestDataUtil.createTestAuthorB();
        Author authorC = TestDataUtil.createTestAuthorC();
        Author authorD = TestDataUtil.createTestAuthorD();
        Author authorE = TestDataUtil.createTestAuthorE();

        underTest.create(authorA);
        underTest.create(authorB);
        underTest.create(authorC);
        underTest.create(authorD);
        underTest.create(authorE);

        List<Author> results = underTest.find();
        assertThat(results).hasSize(5);
        assertThat(results).extracting(Author::getName)
                .containsExactly(
                        authorA.getName(),
                        authorB.getName(),
                        authorC.getName(),
                        authorD.getName(),
                        authorE.getName()
                );

        assertThat(results).extracting(Author::getAge)
                .containsExactly(
                        authorA.getAge(),
                        authorB.getAge(),
                        authorC.getAge(),
                        authorD.getAge(),
                        authorE.getAge()
                );

    }

    @Test
    public void testThatAuthorCanBeUpdated() {
        Author authorA = TestDataUtil.createTestAuthorA();
        underTest.create(authorA);
        authorA = underTest.findOne(1l).get();
        authorA.setName("Nirmala Tai");
        authorA.setAge(66);
        underTest.update(authorA);
        Author test = underTest.findOne(1L).get();
        assertThat(test).isEqualTo(authorA);
    }

    @Test
    public void testThatAuthorCanBeDeleted() {
        Author author = TestDataUtil.createTestAuthorA();
        underTest.create(author);
        Optional<Author> test = underTest.findOne(1L);
        assertThat(test).isPresent();
        underTest.delete(1L);
        test = underTest.findOne(1L);
        assertThat(test).isEmpty();
    }
}











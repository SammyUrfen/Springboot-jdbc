package com.sammy.jdbc.dao;

import com.sammy.jdbc.dao.impl.BookDaoImpl;
import com.sammy.jdbc.domain.Author;
import com.sammy.jdbc.domain.Book;
import com.sammy.jdbc.util.TestDataUtil;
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
public class BookDaoImplIntegrationTests {

    private JdbcTemplate jdbcTemplate;
    private AuthorDao authorDao;
    private BookDaoImpl underTest;

    @Autowired
    public BookDaoImplIntegrationTests(BookDaoImpl underTest, AuthorDao authorDao, JdbcTemplate jdbcTemplate) {
        this.underTest = underTest;
        this.authorDao = authorDao;
        this.jdbcTemplate = jdbcTemplate;
    }


    @Test
    public void testThatBookCanBeCreatedAndRecalled() {
        Author author = TestDataUtil.createTestAuthorA() ;
        authorDao.create(author);
        author = authorDao.findOne(1L).get();

        Book book = TestDataUtil.createTestBookA();
        book.setAuthorId(author.getId());

        underTest.create(book);
        Optional<Book> result = underTest.findOne(book.getIsbn());
        assertThat(result).isPresent();
        assertThat(result.get()).isEqualTo(book);
    }

    @Test
    public void testThatMultipleBooksCanBeCreatedAndRecalled() {
        Author authorA = TestDataUtil.createTestAuthorA() ;
        authorDao.create(authorA);
        authorA = authorDao.findOne(1L).get();

        Author authorB = TestDataUtil.createTestAuthorB() ;
        authorDao.create(authorB);
        authorB = authorDao.findOne(2L).get();

        Book bookA = TestDataUtil.createTestBookA();
        bookA.setAuthorId(authorA.getId());
        Book bookB = TestDataUtil.createTestBookB();
        bookB.setAuthorId(authorB.getId());
        Book bookC = TestDataUtil.createTestBookC();
        bookC.setAuthorId(authorA.getId());
        Book bookD = TestDataUtil.createTestBookD();
        bookD.setAuthorId(authorA.getId());
        Book bookE = TestDataUtil.createTestBookE();
        bookE.setAuthorId(authorB.getId());

        underTest.create(bookA);
        underTest.create(bookB);
        underTest.create(bookC);
        underTest.create(bookD);
        underTest.create(bookE);

        List<Book> result = underTest.find();
        assertThat(result)
                .hasSize(5)
                .containsExactly(bookA, bookB, bookC, bookD, bookE);
    }

    @Test
    public void testThatBookCanBeUpdated() {
        Author authorA = TestDataUtil.createTestAuthorA() ;
        authorDao.create(authorA);
        authorA = authorDao.findOne(1L).get();

        Author authorB = TestDataUtil.createTestAuthorB() ;
        authorDao.create(authorB);
        authorB = authorDao.findOne(2L).get();

        Book bookA = TestDataUtil.createTestBookA();
        bookA.setAuthorId(authorA.getId());
        Book bookB = TestDataUtil.createTestBookB();
        bookB.setAuthorId(authorB.getId());

        underTest.create(bookA);
        underTest.create(bookB);

        Book testA = underTest.findOne(bookA.getIsbn()).get();
        Book testB = underTest.findOne(bookB.getIsbn()).get();

        testA.setIsbn("978-1-1890-1091-0");
        testA.setAuthorId(authorB.getId());
        testA.setTitle("The Beginning After the End");

        testB.setAuthorId(authorA.getId());
        testB.setTitle("Maybe I'll Meet You Again");

        underTest.update(bookA.getIsbn(), testA);
        underTest.update(bookB.getIsbn(), testB);

        bookA = underTest.findOne(testA.getIsbn()).get();
        bookB = underTest.findOne(testB.getIsbn()).get();

        assertThat(bookA).isEqualTo(testA);
        assertThat(bookB).isEqualTo(testB);
    }

    @Test
    public void testThatBookCanBeDeleted() {
        Author author = TestDataUtil.createTestAuthorA() ;
        authorDao.create(author);
        author = authorDao.findOne(1L).get();

        Book book = TestDataUtil.createTestBookA();
        book.setAuthorId(author.getId());

        underTest.create(book);
        Optional<Book> result = underTest.findOne(book.getIsbn());
        assertThat(result).isPresent();

        underTest.delete(result.get().getIsbn());
        result = underTest.findOne(book.getIsbn());
        assertThat(result).isEmpty();
    }
}

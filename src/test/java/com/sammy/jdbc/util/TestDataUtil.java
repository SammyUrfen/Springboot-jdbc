package com.sammy.jdbc.util;

import com.sammy.jdbc.domain.Author;
import com.sammy.jdbc.domain.Book;

public final class TestDataUtil {
    private TestDataUtil() {}

    public static Author createTestAuthorA() {
        return Author.builder()
                .name("Abigail Rose")
                .age(80)
                .build();
    }
    public static Author createTestAuthorB() {
        return Author.builder()
                .name("Shanaya Malik")
                .age(32)
                .build();
    }
    public static Author createTestAuthorC() {
        return Author.builder()
                .name("Ajit Powar")
                .age(48)
                .build();
    }
    public static Author createTestAuthorD() {
        return Author.builder()
                .name("Gustave Briggs")
                .age(28)
                .build();
    }
    public static Author createTestAuthorE() {
        return Author.builder()
                .name("Tatsuki Fujimoto")
                .age(35)
                .build();
    }


    public static Book createTestBookA() {
        return Book.builder()
                .isbn("978-1-2345-6789-0")
                .title("The Shadow in the Attic")
                .authorId(1L)
                .build();
    }
    public static Book createTestBookB() {
        return Book.builder()
                .isbn("978-1-2345-1091-0")
                .title("The Habits of Tomorrow")
                .authorId(1L)
                .build();
    }
    public static Book createTestBookC() {
        return Book.builder()
                .isbn("978-1-2345-0928-0")
                .title("Multiple Reasons To Live")
                .authorId(1L)
                .build();
    }
    public static Book createTestBookD() {
        return Book.builder()
                .isbn("978-1-2345-1083-0")
                .title("Fire Punch")
                .authorId(1L)
                .build();
    }
    public static Book createTestBookE() {
        return Book.builder()
                .isbn("978-1-2345-8012-0")
                .title("Fragrance of a Flower")
                .authorId(1L)
                .build();
    }
}

package org.example;

import org.example.dao.AuthorDao;
import org.example.dao.BookDao;
import org.example.dto.BookFilter;
import org.example.entity.Book;

import java.sql.Date;
import java.sql.SQLException;

public class JdbcRunner {
    public static void main(String[] args) throws SQLException {
        var bookDao = BookDao.getInstance();

        var authorDao = AuthorDao.getInstance();

        Book book = new Book();
        book.setDate(Date.valueOf("12-04-2022"));
        book.setPages(456);
        //book.setAuthor(6L);

        bookDao.save(book);
        bookDao.delete(3L);

        System.out.println(bookDao.findAll());
        System.out.println(bookDao.findById(5L));
        Book book1 = bookDao.findById(5L).get();
        book1.setPages(345);
        System.out.println(bookDao.update(book1));

        var filter = new BookFilter(null, 4L, 5, 0 );
        System.out.println(bookDao.findAll(filter));

        System.out.println(authorDao.findAll());
    }
}

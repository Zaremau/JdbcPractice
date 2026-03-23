package org.example.entity;

import java.sql.Date;
import java.util.Objects;

public class Book {
    private Long book_id;
    private String book_name;
    private Date date;
    private int pages;
    private Author author;

    public Book(Long book_id, String bookName, Date date, int pages, Author author) {
        this.book_id = book_id;
        book_name = bookName;
        this.date = date;
        this.pages = pages;
        this.author = author;
    }

    public Book() {
    }

    public String getBook_name() {
        return book_name;
    }

    public void setBook_name(String book_name) {
        this.book_name = book_name;
    }

    public Long getBook_id() {
        return book_id;
    }

    public void setBook_id(Long book_id) {
        this.book_id = book_id;
    }

    public java.sql.Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        this.pages = pages;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    @Override
    public String toString() {
        return "Book{" +
               "book_id=" + book_id +
               ", book_name='" + book_name + '\'' +
               ", date=" + date +
               ", pages=" + pages +
               ", author_id=" + author +
               '}';
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Book book = (Book) object;
        return pages == book.pages && Objects.equals(book_id, book.book_id) && Objects.equals(book_name, book.book_name) && Objects.equals(date, book.date) && Objects.equals(author, book.author);
    }

    @Override
    public int hashCode() {
        return Objects.hash(book_id, book_name, date, pages, author);
    }
}

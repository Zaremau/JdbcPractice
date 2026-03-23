package org.example.entity;

import java.util.Objects;

public class Author {
    private Long author_id;
    private String name;
    private String surname;

    public Author(Long author_id, String name, String surname) {
        this.author_id = author_id;
        this.name = name;
        this.surname = surname;
    }

    public Author() {
    }

    public Long getAuthor_id() {
        return author_id;
    }

    public void setAuthor_id(Long author_id) {
        this.author_id = author_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    @Override
    public String toString() {
        return "Author{" +
               "author_id=" + author_id +
               ", name='" + name + '\'' +
               ", surname='" + surname + '\'' +
               '}';
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Author author = (Author) object;
        return Objects.equals(author_id, author.author_id) && Objects.equals(name, author.name) && Objects.equals(surname, author.surname);
    }

    @Override
    public int hashCode() {
        return Objects.hash(author_id, name, surname);
    }
}

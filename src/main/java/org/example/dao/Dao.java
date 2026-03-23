package org.example.dao;

import org.example.entity.Book;

import java.util.List;
import java.util.Optional;

public interface Dao<K, E> {
    E save(E e);
    boolean delete(K id);
    List<E> findAll();
    Optional<E> findById(K id);
}

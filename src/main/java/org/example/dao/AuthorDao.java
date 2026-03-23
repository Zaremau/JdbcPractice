package org.example.dao;

import org.example.entity.Author;
import org.example.entity.Book;
import org.example.exception.DaoException;
import org.example.utils.ConnectionManager;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AuthorDao implements Dao<Long, Author> {
    private final static AuthorDao INSTANCE = new AuthorDao();

    private final static String FIND_ALL_SQL = """
            SELECT author_id, name, surname
            FROM author
            """;

    private final static String FIND_BY_ID_SQL = FIND_ALL_SQL + """
            WHERE author_id = ?
            """;

    @Override
    public Author save(Author author) {
        return null;
    }

    @Override
    public boolean delete(Long id) {
        return false;
    }

    @Override
    public List<Author> findAll() {
        try(var connection = ConnectionManager.get();
            var statement = connection.prepareStatement(FIND_ALL_SQL)) {
            List<Author> authors = new ArrayList<>();
            var result = statement.executeQuery();
            while (result.next()){
                Author author = buildAuthor(result);
                authors.add(author);
            }
            return authors;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Optional<Author> findById(Long id) {
       try(var connection = ConnectionManager.get()) {
           return findById(id, connection);
       } catch (SQLException e) {
           throw new DaoException(e);
       }
    }

    private Author buildAuthor(ResultSet result) throws SQLException {
        return new Author(result.getLong("author_id"),
                result.getString("name"),
                result.getString("surname"));
    }

    public Optional<Author> findById(Long id, Connection connection) {
        try(var statement = connection.prepareStatement(FIND_BY_ID_SQL)) {
            statement.setLong(1, id);
            var result = statement.executeQuery();

            Author author = null;

            if(result.next()){
                author = buildAuthor(result);
            }
            return Optional.ofNullable(author);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static AuthorDao getInstance(){
        return INSTANCE;
    }
    private AuthorDao() {
    }
}
